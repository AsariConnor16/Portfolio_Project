import components.map.Map;
import components.map.Map1L;
import components.sequence.Sequence;
import components.sequence.Sequence1L;
import components.set.Set;
import components.set.Set1L;

/**
 * @convention <pre>
 *   1 <= currentFloor <= topFloor
 *   && for all x: integer
 *        (if x is in this.buttonsPressed, then (1 <= x <= topFloor))
 *   && for all y: integer
 *        (if y is in domain(this.requests), then (1 <= y <= topFloor
 *          && this.requests.value(y) /= empty_set))
 *   && for all c : String
 *        (if c is in domain(this.activeCommands), then c is an integer where
 *        (1 <= c <= topFloor) concatenated with "" or "DOWN" or "UP")
 *  && this.floorsTravelled >= 0
 *  && for all t : integer
 *        (if t is in this.responseTimes, then (t >= 0))
 * </pre>
 *
 * @correspondence <pre>
 *   currentFloor = this.currentFloor
 *   && directionTravelling = this.directionTravelling
 *   && buttonsPressed = this.buttonsPressed
 *   && requests = this.requests
 *   && topFloor = the highest floor that the elevator can reach
 * [this.buttonsPressed is the mathematical set of all floor integers whose
 *  corresponding buttons have been pressed on the interior of the elevator;
 *  and this.requests is a map from floor integers (domain) to non-empty sets
 *  of Directions (values), representing active outside calls where
 *  passengers on a given floor are requesting travel.] [floorsTravelled is
 *  the non-decreasing int that represents the total number of floors the elevator
 *  has travelled throughout its existence]. [activeCommands is the map of floor+type
 *  buttons and requests (domain) and the value of floorsTravelled at the time
 *  when the button or request was placed (values)]. [responseTimes is the Sequence
 *  of responseTimes for each satisfied command. For each x in |responseTimes|,
 *  responseTimes[x] =
 *  (floorsTravelled when command x was satisfied - floorsTravelled
 *  when command x was placed)].
 * </pre>
 *
 * @author Connor Asari
 */

public class Elevator2 extends ElevatorSecondary {
    /**
     * The current floor of the elevator.
     */
    private int currentFloor;

    /**
     * The direction the elevator is currently travelling.
     */
    private Direction directionTravelling;

    /**
     * The Set containing the floor numbers of buttons pressed inside the
     * elevator.
     */
    private Set<Integer> buttonsPressed;

    /**
     * The Map<K,V> of requested floors where K is the requested floor number
     * and V is the non-empty Set of Directions requested.
     */
    private Map1L<Integer, Set<Direction>> requests;

    /**
     * The highest floor to which the elevator can travel.
     */
    private int topFloor;

    /**
     * The total number of floors the elevator has travelled.
     */
    private int floorsTravelled;

    /**
     * Stores active commands (buttons or requests) paired with the value of
     * floorsTravelled when the command was placed.
     */
    private Map1L<String, Integer> activeCommands;

    /**
     * The response times for each satisfied command (button or request).
     */
    private Sequence1L<Integer> responseTimes;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        final int ten = 10;

        this.currentFloor = 1;
        this.directionTravelling = Direction.UP;
        this.buttonsPressed = new Set1L<Integer>();
        this.requests = new Map1L<Integer, Set<Direction>>();
        this.topFloor = ten;
        this.floorsTravelled = 0;
        this.activeCommands = new Map1L<String, Integer>();
        this.responseTimes = new Sequence1L<Integer>();
    }

    /**
     * No argument constructor. This is the default constructor.
     */
    public Elevator2() {
        this.createNewRep();
    }

    /**
     * Constructor that sets {@code topFloor} to the value of {@code top}.
     *
     * @param top
     *            the value of which to set as the topFloor the elevator can
     *            reach.
     * @requires 1 <= top
     */
    public Elevator2(int top) {
        assert 1 <= top : "ERROR: top must be at least 1";

        this.createNewRep(); //call create new rep
        this.topFloor = top; //overwrite topFloor
    }

    @Override
    public Elevator newInstance() {
        try {
            return this.getClass().getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError("Cannot construct object of type "
                    + this.getClass().getName());
        }
    }

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public void transferFrom(Elevator e) {
        assert e != null : "Parameter cannot be null";
        assert e != this : "Parameter cannot be the same object as this";
        assert e instanceof Elevator2 : "Parameter must be same dynamic type as this";

        Elevator2 localE = (Elevator2) e; //cast e as an instance of Elevator2

        //set all internal variables of this equal to those of localE
        this.currentFloor = localE.currentFloor;
        this.directionTravelling = localE.directionTravelling;
        this.buttonsPressed = localE.buttonsPressed;
        this.requests = localE.requests;
        this.topFloor = localE.topFloor;
        this.floorsTravelled = localE.floorsTravelled;
        this.activeCommands = localE.activeCommands;
        this.responseTimes = localE.responseTimes;

        localE.createNewRep(); //clear localE
    }

    /**
     * Returns the current floor that the elevator is on.
     *
     * @return the current floor of the elevator
     */
    @Override
    public int getCurrentFloor() {
        return this.currentFloor;
    }

    /**
     * Sets the current floor of the elevator to {@code floor}.
     *
     * @param floor
     *            the floor of which to set currentFloor
     * @requires 1 <= floor <= topFloor
     * @updates this
     * @ensures currentFloor = floor
     */
    @Override
    public void setCurrentFloor(int floor) {
        assert 1 <= floor : "Floor must be at least 1";
        assert floor <= this.topFloor : "Floor cannot be greater than topFloor";

        this.currentFloor = floor;
    }

    /**
     * Returns the direction in which the elevator is currently travelling.
     *
     * @return UP iff directionTravelling = UP, DOWN otherwise
     */
    @Override
    public Direction getDirection() {
        return this.directionTravelling;
    }

    /**
     * Sets directionTravelling to the value of {@code d}.
     *
     * @param d
     *            the direction of which to set directionTravelling
     * @updates this
     * @ensures directionTravelling = d
     */
    @Override
    public void setDirection(Direction d) {
        this.directionTravelling = d;
    }

    /**
     * Adds {@code floor} to the set of buttons pressed.
     *
     * @requires [1 <= floor <= topFloor] && [!buttonsPressed.contains(floor)]
     * @updates this
     * @param floor
     *            the floor to add to buttonsPressed
     * @ensures buttonsPressed = #buttonsPressed union {floor}
     */
    @Override
    public void pressButton(int floor) {
        assert !this.buttonsPressed
                .contains(floor) : "Floor has already been pressed";
        assert 1 <= floor : "Floor must be at least 1";
        assert floor <= this.topFloor : "Floor cannot be greater than topFloor";

        this.buttonsPressed.add(floor);

        String floorID = Integer.toString(floor);
        this.activeCommands.add(floorID, this.floorsTravelled);
    }

    /**
     * Removes {@code floor} from the set of buttons pressed.
     *
     * @requires buttonsPressed.contains(floor)
     * @updates this
     * @param floor
     *            the floor to remove from buttonsPressed
     * @ensures buttonsPressed = #buttonsPressed \ {floor}
     */
    @Override
    public void unpressButton(int floor) {
        assert this.buttonsPressed
                .contains(floor) : "Floor is not already pressed";

        this.buttonsPressed.remove(floor); //remove floor from buttonsPressed

        String floorID = Integer.toString(floor);

        //start is the previously stored value of floorsTravelled when the button
        //was pressed
        //finish is the current value of floorsTravelled
        int start = this.activeCommands.value(floorID);
        int finish = this.floorsTravelled;
        int difference = finish - start;

        //add the net floorsTravelled to the end of responseTimes, and remove
        //the button from activeCommands
        this.responseTimes.add(this.responseTimes.length(), difference);
        this.activeCommands.remove(floorID);
    }

    /**
     * Returns buttonsPressed.
     *
     * @return buttonsPressed
     */
    @Override
    public Set<Integer> getButtonsPressed() {
        return this.buttonsPressed;
    }

    /**
     * Adds {@code floor}, {@code d} to the Map<Integer, Set<Direction>> of
     * requests.
     *
     * @param floor
     *            the floor requested
     * @param d
     *            the direction requested
     * @requires 1 <= floor <= topFloor && [!requests.hasKey(floor) ||
     *           !requests.value(floor).contains(d))]
     * @updates this
     * @ensures if floor is already in the domain of requests, add d to its
     *          associated Set<Direction>. Otherwise, add {(floor, {d})} to
     *          requests.
     */
    @Override
    public void makeRequest(int floor, Direction d) {
        assert 1 <= floor : "Floor must be at least 1";
        assert floor <= this.topFloor : "Floor cannot be greater than topFloor";
        assert !this.requests.hasKey(floor)
                || !this.requests.value(floor).contains(
                        d) : "A request for this floor and direciton already exists";

        if (this.requests.hasKey(floor)) {
            this.requests.value(floor).add(d);
        } else {
            Set<Direction> temp = new Set1L<Direction>();
            temp.add(d);
            this.requests.add(floor, temp);
        }

        //Add the floor and the current value of floorsTravelled to activeCommands
        String floorID = Integer.toString(floor) + d;
        this.activeCommands.add(floorID, this.floorsTravelled);
    }

    /**
     * Removes {@code d} from the directions requested at {@code floor}. If no
     * directions remain at {@code floor}, the key {@code floor} is removed from
     * requests.
     *
     * @param floor
     *            the floor whose Set<Direction> at which to look
     * @param d
     *            the direction to remove
     * @requires requests.contains(floor) = true &&
     *           requests.value(floor).contains(d)
     * @updates this
     * @ensures if #requests.value(floor) = {d} then requests = #requests
     *          without key floor else requests = #requests with value(floor)
     *          replaced by #requests.value(floor) \ {d}
     */
    @Override
    public void unmakeRequest(int floor, Direction d) {
        assert this.requests
                .hasKey(floor) : "No existing requests at this floor";
        assert this.requests.value(floor).contains(
                d) : "That direction is not an existing request at this floor";

        //remove the direction from its Set
        this.requests.value(floor).remove(d);
        //if that Set is now empty, remove the entire pair
        if (this.requests.value(floor).size() == 0) {
            this.requests.remove(floor);
        }

        String floorID = Integer.toString(floor) + d;

        //start is the previously stored value of floorsTravelled when the button
        //was pressed
        //finish is the current value of floorsTravelled
        int start = this.activeCommands.value(floorID);
        int finish = this.floorsTravelled;
        int difference = finish - start;

        //add the net floorsTravelled to the end of responseTimes, and remove
        //the button from activeCommands
        this.responseTimes.add(this.responseTimes.length(), difference);
        this.activeCommands.remove(floorID);
    }

    /**
     * Returns requests.
     *
     * @return requests
     */
    @Override
    public Map1L<Integer, Set<Direction>> getRequests() {
        return this.requests;
    }

    /**
     * Returns the topFloor.
     *
     * @return topFloor
     */
    @Override
    public int getTopFloor() {
        return this.topFloor;
    }

    /**
     * Returns the floors travelled by the elevator.
     *
     * @return the floors travelled by the elevator
     */
    @Override
    public int getFloorsTravelled() {
        return this.floorsTravelled;
    }

    /**
     * Adds x to floorsTravelled.
     *
     * @updates this
     * @requires x >= 0
     * @ensures floorsTravlled = #floorsTravlled + x
     */
    @Override
    public void addFloorsTravelled(int x) {
        assert x >= 0 : "ERROR: x must be at least 0";
        this.floorsTravelled += x;
    }

    /**
     * Returns the active commands of the elevator.
     *
     * @return activeCommands
     */
    @Override
    public Map<String, Integer> getActiveCommands() {
        return this.activeCommands;
    }

    /**
     * Returns the response times of the elevator.
     *
     * @return responseTimes
     */
    @Override
    public Sequence<Integer> getResponseTimes() {
        return this.responseTimes;
    }
}