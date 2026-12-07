import components.map.Map;
import components.set.Set;

/**
 * Layered implementations of secondary methods for {@code Elevator}.
 *
 * @author Connor Asari
 */
public abstract class ElevatorSecondary implements Elevator {
    /**
     * Finds the next floor to which the elevator should travel next using
     * Statehouse implementation.
     *
     * @return the next floor to which to travel
     * @ensures IF activeCommands is not empty, findNextFloor = the closest
     *          floor from current in the direction the elevator is currently
     *          travelling that exists in activeCommands. If no such value
     *          exists, findNextFloor = the closest floor from current in the
     *          opposite direction the elevator is currently travelling. ELSE
     *          findNextFloor = currentFloor
     */
    @Override
    public int findNextFloor() {
        //assume the elevator doesn't need to go anywhere
        int current = this.getCurrentFloor(); //current=3
        int result = current;

        //get activeCommands and directon
        Map<String, Integer> activeCommands = this.getActiveCommands();
        Direction d = this.getDirection();

        //if there are any active commands
        if (activeCommands.size() > 0) {
            //if the elevator is currently travelling up,
            if (d == Direction.UP) {
                //find the next command above current floor in direction UP
                result = this.findNextCommandUp(activeCommands);
            } else {
                //otherwise, find the next command below curent in direction DOWN
                result = this.findNextCommandDown(activeCommands);
            }
        }
        return result;
    }

    /**
     * Finds the next floor to which the elevator should travel next using
     * Archer implementation.
     *
     * @return the next floor to which to travel
     * @ensures IF activeCommands is not empty, findNextFloorArcher =
     *          findNextFloor. ELSE findNextFloorArcher = 1
     */
    @Override
    public int findNextFloorArcher() {
        //assume the elevator should go to floor 1 (this is the key difference between
        //this implementation and findNextFloor)
        int result = 1;

        //get activeCommands
        Map<String, Integer> activeCommands = this.getActiveCommands();

        //if there are any active commands
        if (activeCommands.size() > 0) {
            //simply call findNextFloor
            result = this.findNextFloor();
        }
        return result;
    }

    /**
     * Moves the elevator to floor {@code target} and makes a stop at floor
     * {@code target} in the direction in which the elevator travelled to get
     * there. Also, if the next floor at which to stop is also {@code target}, a
     * stop in both directions is made.
     *
     * @param target
     *            the target floor to which to travel.
     * @updates this
     * @requires 1 <= target <= topFloor && target == findNextFloor()
     * @ensures currentFloor = target
     */
    @Override
    public void goToNextFloor(int target) {
        assert 1 <= target : "Floor must be at least 1";
        assert target <= this
                .getTopFloor() : "Floor cannot be greater than topFloor";

        //get the original floor
        int originalFloor = this.getCurrentFloor();

        //set current floor as target floor and adjust floorsTravelled accordingly
        this.setCurrentFloor(target);
        this.addFloorsTravelled(Math.abs(target - originalFloor));

        //if we need to travel up to get to target,
        if (originalFloor < target) {
            //set direction as up and stop at target floor with direction UP
            this.setDirection(Direction.UP);
            this.stop(Direction.UP);
        } else if (originalFloor > target) {
            //else if we need to travel down to get to target,
            //set direction as down and stop at target floor with direction DOWN
            this.setDirection(Direction.DOWN);
            this.stop(Direction.DOWN);
        } else {
            //else if originalFloor = target, make a stop in the current direction
            this.stop(this.getDirection());
        }

        //if the next floor is also target, make a stop in both directions
        if (this.findNextFloor() == target) {
            this.stop(Direction.UP);
            this.stop(Direction.DOWN);
        }
    }

    /**
     * 'stops' the elevator at its current floor. If {@code currentFloor} is in
     * buttonsPressed, it is removed from buttonsPressed. If
     * {@code currentFloor} is in requests and {@code d} is in the
     * Set<Direction> associated with {@code currentFloor}, {@code d} is removed
     * from the Set<Direction>.
     *
     * @param d
     *            direction the elevator is travelling when the stop is made
     * @updates this
     * @ensures !buttonsPressed.contains(currentFloor) &&
     *          ![requests.contains(currentFloor) &&
     *          requests.value(currentFloor).contains(d)]
     */
    @Override
    public void stop(Direction d) {
        int floor = this.getCurrentFloor();
        Set<Integer> buttons = this.getButtonsPressed();
        Map<Integer, Set<Direction>> requests = this.getRequests();

        //if buttons contains floor, remove it
        if (buttons.contains(floor)) {
            this.unpressButton(floor);
        }
        //if requests contains floor and its Set<Direction> contains d,
        if (requests.hasKey(floor) && requests.value(floor).contains(d)) {
            //remove d from the Set<Direction>
            this.unmakeRequest(floor, d);
        }
    }

    /**
     * Finds the next command in the direction UP.
     *
     * @param c
     *            the activeCommands for the elevator
     * @return the next command in the direction UP.
     * @ensures findNextCommandUp = the closest button or UP request above
     *          current floor. If none was found, findNextCommandUp = the
     *          closest DOWN request above current. If still none was found,
     *          findNextCommandUp = findNextCommandDown
     */
    private int findNextCommandUp(Map<String, Integer> c) {
        assert c.size() > 0 : "ERROR: activeCommands cannot be empty";

        int current = this.getCurrentFloor();
        int result = current; //start searching from the current floor
        boolean found = false;

        //look at every floor between current and topFloor+1 (counting up)
        while (!found && result < this.getTopFloor() + 1) {
            String button = Integer.toString(result);
            String requestUp = Integer.toString(result) + "UP";
            //if activeCommands has a button for that floor or has an UP request
            //for that floor, we found result
            if (c.hasKey(button) || c.hasKey(requestUp)) {
                found = true;
            } else {
                //otherwise, increment and keep looking
                result++;
            }
        }

        //if we didn't find anything in the first loop,
        if (!found) {
            result = this.getTopFloor() + 1; //reset result back to top floor
            //look at every floor between current and topFloor+1
            while (!found && result != current) {
                String requestDown = Integer.toString(result) + "DOWN";
                //this time look for a DOWN request
                if (c.hasKey(requestDown)) {
                    found = true;
                } else {
                    result--;
                }
            }
        }

        //if we still didn't find anything in the first two loops, call the down
        //version of this method
        if (!found) {
            result = this.findNextCommandDown(c);
        }
        return result;
    }

    /**
     * Finds the next command in the direction DOWN.
     *
     * @param c
     *            the activeCommands for the elevator
     * @return the next command in the direction DOWN
     * @ensures findNextCommandDown = the closest button or DOWN request below
     *          current floor. If none was found, findNextCommandDown = the
     *          closest UP request below current. If still none was found,
     *          findNextCommandDown = findNextCommandUp
     */
    private int findNextCommandDown(Map<String, Integer> c) {
        assert c.size() > 0 : "ERROR: activeCommands cannot be empty";

        int current = this.getCurrentFloor();
        int result = current; //start searching from the current floor
        boolean found = false;

        //look at every floor between current and 1 (counting down)
        while (!found && result > 0) {
            String button = Integer.toString(result);
            String requestDown = Integer.toString(result) + "DOWN";
            //if activeCommands has a button for that floor or has an DOWN request
            //for that floor, we found result
            if (c.hasKey(button) || c.hasKey(requestDown)) {
                found = true;
            } else {
                //otherwise, decrement and keep looking
                result--;
            }
        }

        //if we didn't find anything in the first loop,
        if (!found) {
            result = 1; //reset result back to 1
            //look at every floor between current and 1 again
            while (!found && result != current) {
                String requestUp = Integer.toString(result) + "UP";
                //this time look for a UP request
                if (c.hasKey(requestUp)) {
                    found = true;
                } else {
                    result++;
                }
            }
        }

        //if we still didn't find anything in the first two loops, call the up
        //version of this method
        if (!found) {
            result = this.findNextCommandUp(c);
        }
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        boolean result = false;
        //if this and obj are aliases, result is true
        if (this == obj) {
            result = true;
        } else if (obj == null || !(obj instanceof Elevator)) {
            //if obj is null or obj isn't an instance of Elevator, result is false
            result = false;
        } else {
            //if neither of the previous checks yieled an answer, compare object values
            //cast obj as an Elevator
            Elevator other = (Elevator) obj;
            //compare all the internal variables
            result = (this.getCurrentFloor() == other.getCurrentFloor())
                    && (this.getDirection() == other.getDirection())
                    && (this.getButtonsPressed()
                            .equals(other.getButtonsPressed()))
                    && (this.getRequests().equals(other.getRequests())
                            && (this.getTopFloor() == other.getTopFloor())
                            && (this.getFloorsTravelled() == other
                                    .getFloorsTravelled())
                            && this.getActiveCommands()
                                    .equals(other.getActiveCommands())
                            && this.getResponseTimes()
                                    .equals(other.getResponseTimes()));
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Current Floor: ").append(this.getCurrentFloor());
        sb.append("\n");
        sb.append("Direction Travelling: ").append(this.getDirection());
        sb.append("\n");
        sb.append("Buttons Pressed Inside: ").append(this.getButtonsPressed());
        sb.append("\n");
        sb.append("Requests: ").append(this.getRequests());
        sb.append("\n");
        sb.append("Top Floor: ").append(this.getTopFloor());
        sb.append("\n");
        sb.append("Floors Travelled: ").append(this.getFloorsTravelled());
        sb.append("\n");
        sb.append("Active Commands: ").append(this.getActiveCommands());
        sb.append("\n");
        sb.append("Response Times: ").append(this.getResponseTimes());
        return sb.toString();
    }
}
