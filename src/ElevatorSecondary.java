import components.map.Map;
import components.set.Set;

/**
 * Layered implementations of secondary methods for {@code Elevator}.
 *
 * @author Connor Asari
 */
public abstract class ElevatorSecondary implements Elevator {
    /**
     * Finds the next floor to which the elevator should travel next.
     *
     * @return the next floor to which to travel
     * @ensures IF buttonsPressed is not empty OR requests is not empty,
     *          findNextFloor = the closest floor from current in the direction
     *          the elevator is currently travelling that exists in
     *          buttonsPressed or requests. If no such value exists,
     *          findNextFloor = the closest floor from current in the opposite
     *          direction the elevator is currently travelling. ELSE
     *          findNextFloor = currentFloor
     */
    @Override
    public int findNextFloor() {
        //assume the elevator doesn't need to go anywhere
        int current = this.getCurrentFloor();
        int result = current;

        //get buttons pressed, requests, and direction
        Set<Integer> buttons = this.getButtonsPressed();
        Map<Integer, Set<Direction>> requests = this.getRequests();
        Direction d = this.getDirection();
        int top = this.getTopFloor();

        //if there are any buttons pressed or active requests
        if (buttons.size() > 0 || requests.size() > 0) {
            //if the elevator is currently travelling up,
            if (d == Direction.UP) {
                int maxButton = top + 1;
                int maxRequest = top + 1;

                //if there are buttons pressed
                //find the lowest floor above current that has its button pressed
                if (buttons.size() > 0) {
                    maxButton = this.findNextButtonUp(buttons);
                }

                //if there are requests made
                //find the lowest floor above current that is being requested
                if (requests.size() > 0) {
                    maxRequest = this.findNextRequestUp(requests);
                }

                //Case 1: one is (current, top] and the other is top+1
                //Response: find minimum

                //Case 2: both are (current, top]
                //Response: find minimum

                //Case 3: both are [1, current)
                //Response: find maximum

                //Case 4: one is [1,current) and the other is top+1
                //Response: find minimum

                //Case 5: one is [1,current) and the other is (current, topFloor]
                //Response: find maximum

                //Case 6: one is current and the other is (current, topFloor}
                //Response: find maximum

                //Case 7: one is current and the other is [1, current)
                //Response: find maximum

                int lower = Math.min(maxButton, maxRequest);
                int higher = Math.max(maxButton, maxRequest);

                if (lower > current || higher == top + 1) {
                    result = lower;
                } else {
                    result = higher;
                }
            } else {
                int minButton = -1; //find the min button pressed
                int minRequest = -1; //find the min floor requested

                //if there are buttons pressed
                //find the highest floor below current that has its button pressed
                if (buttons.size() > 0) {
                    minButton = this.findNextButtonDown(buttons);
                }
                //if there are any active requests, find the minimum floor requested
                //find the highest floor below current that has a request
                if (requests.size() > 0) {
                    minRequest = this.findNextRequestDown(requests);
                }

                int lower = Math.min(minButton, minRequest);
                int higher = Math.max(minButton, minRequest);

                if (higher < current || lower == -1) {
                    result = higher;
                } else {
                    result = lower;
                }
            }
        }
        return result;
    }

    /**
     * Finds the next floor to which the elevator should travel next using
     * Archer implementation.
     *
     * @return the next floor to which to travel
     * @ensures IF buttonsPressed is not empty OR requests is not empty,
     *          findNextFloorArcher = findNextFloor. ELSE findNextFloorArcher =
     *          1
     */
    @Override
    public int findNextFloorArcher() {
        //assume the elevator should go to floor 1 (this is the key difference between
        //this implementation and findNextFloor)
        int result = 1;

        //get buttons pressed, requests
        Set<Integer> buttons = this.getButtonsPressed();
        Map<Integer, Set<Direction>> requests = this.getRequests();

        //if there are any buttons pressed or active requests
        if (buttons.size() > 0 || requests.size() > 0) {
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

        //get currentFloor
        int originalFloor = this.getCurrentFloor();

        //set current floor as target floor and adjust floorsTravelled accordingly
        this.setCurrentFloor(target);
        this.addFloorsTravelled(Math.abs(target - originalFloor));

        //if we need to travel up to get to target,
        if (originalFloor < target) {
            this.setDirection(Direction.UP);
            this.stop(Direction.UP);
        } else if (originalFloor > target) {
            //else if we need to travel down to get to target,
            this.setDirection(Direction.DOWN);
            this.stop(Direction.DOWN);
        } else {
            //else if originalFloor = target, make a stop in the current direction
            this.stop(this.getDirection());
        }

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
     * Finds and returns the closest value in a Set above the value of
     * {@code currentFloor} and below the value of {@code topFloor}. If no such
     * values exists, returns {@code topFloor} + 1.
     *
     * @param s
     *            the set of which to search
     * @requires s /= empty_set
     * @return the closest value above currentFloor in the set
     */
    private int findNextButtonUp(Set<Integer> s) {
        assert s.size() > 0 : "ERROR: buttonsPressed cannot be empty";

        int result = this.getCurrentFloor() + 1;
        while (!s.contains(result) && result < this.getTopFloor() + 1) {
            result++;
        }
        if (result == this.getTopFloor() + 1) {
            while (!s.contains(result) && result > -1) {
                result--;
            }
        }
        return result;
    }

    /**
     * Finds and returns the closest value in a Set below the value of
     * {@code currentFloor} and above 1. If no such values exists, returns -1.
     *
     * @param s
     *            the set of which to search
     * @requires s /= empty_set
     * @return the closest value below currentFloor in the set
     */
    private int findNextButtonDown(Set<Integer> s) {
        assert s.size() > 0 : "ERROR: buttonsPressed cannot be empty";

        int result = this.getCurrentFloor() - 1;
        while (!s.contains(result) && result > -1) {
            result--;
        }
        if (result == -1) {
            while (!s.contains(result) && result < this.getTopFloor() + 1) {
                result++;
            }
        }
        return result;
    }

    /**
     * Finds and returns the closest key in a Map above the value of
     * {@code currentFloor} and less than {@code topFloor}. If no such values
     * exists, returns {@code topFloor} + 1.
     *
     * @param m
     *            the map of which to search
     * @requires map /= empty_map
     * @return the closest key value above currentFloor in the map
     */
    private int findNextRequestUp(Map<Integer, Set<Direction>> m) {
        assert m.size() > 0 : "ERROR: requests cannot be empty";

        int result = this.getCurrentFloor() + 1;

        //while m doesn't have result OR m has result but not in the direction UP
        while ((!m.hasKey(result) && result < this.getTopFloor() + 1)
                || (m.hasKey(result)
                        && !m.value(result).contains(Direction.UP))) {
            result++;
        }

        //if no floors were found in the previous loop
        if (result == this.getTopFloor() + 1) {
            //and check if m has result (in either direction)
            while (!m.hasKey(result) && result > -1) {
                result--;
            }
        }
        return result;
    }

    /**
     * Finds and returns the closest key in a Map below the value of
     * {@code currentFloor} and below 1. If no such values exists, returns -1.
     *
     * @param m
     *            the map of which to search
     * @requires map /= empty_map
     * @return the closest key value below currentFloor in the map
     */
    private int findNextRequestDown(Map<Integer, Set<Direction>> m) {
        assert m.size() > 0 : "ERROR: requests cannot be empty";

        int result = this.getCurrentFloor() - 1;

        //while m doesn't have result OR m has result but not in the direction DOWN
        while ((!m.hasKey(result) && result > -1) || (m.hasKey(result)
                && !m.value(result).contains(Direction.DOWN))) {
            result--;
        }

        //if no floors were found in the previous loop
        if (result == -1) {
            //and check if m has result (in either direction)
            while (!m.hasKey(result) && result < this.getTopFloor() + 1) {
                result++;
            }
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