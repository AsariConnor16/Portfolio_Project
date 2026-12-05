import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.map.Map;
import components.map.Map1L;
import components.sequence.Sequence;
import components.sequence.Sequence1L;
import components.set.Set;
import components.set.Set1L;

public abstract class ElevatorKernelTest {

    /**
     * Constructor fixture to be implemented by the concrete test class.
     */
    protected abstract Elevator constructorTest();

    /**
     * Constructor fixture to be implemented by the concrete test class.
     */
    protected abstract Elevator constructorTest(int topFloor);

    /**
     * Test no-argument constructor.
     */
    @Test
    public final void testNoArgConstructor() {
        Elevator x = this.constructorTest();

        //check all of the internal variables
        assertEquals(1, x.getCurrentFloor());
        assertEquals(Elevator.Direction.UP, x.getDirection());
        assertEquals(new Set1L<Integer>(), x.getButtonsPressed());
        assertEquals(new Map1L<Integer, Set<Elevator.Direction>>(),
                x.getRequests());
        assertEquals(10, x.getTopFloor());
        assertEquals(0, x.getFloorsTravelled());
        assertEquals(new Map1L<String, Integer>(), x.getActiveCommands());
        assertEquals(new Sequence1L<Integer>(), x.getResponseTimes());
    }

    /**
     * Test top floor constructor.
     */
    @Test
    public final void testTopFloorConstructor() {
        Elevator x = this.constructorTest(55);

        //check all of the internal variables
        assertEquals(1, x.getCurrentFloor());
        assertEquals(Elevator.Direction.UP, x.getDirection());
        assertEquals(new Set1L<Integer>(), x.getButtonsPressed());
        assertEquals(new Map1L<Integer, Set<Elevator.Direction>>(),
                x.getRequests());
        assertEquals(55, x.getTopFloor());
        assertEquals(0, x.getFloorsTravelled());
        assertEquals(new Map1L<String, Integer>(), x.getActiveCommands());
        assertEquals(new Sequence1L<Integer>(), x.getResponseTimes());
    }

    /**
     * Test setCurrentFloor and getCurrentFloor when elevator is created then
     * set to floor 3.
     */
    @Test
    public final void testCurrentFloor3() {
        Elevator x = this.constructorTest();
        x.setCurrentFloor(3);

        assertEquals(3, x.getCurrentFloor());
    }

    /**
     * Test setCurrentFloor and getCurrentFloor when elevator is created then
     * set to floor 9.
     */
    @Test
    public final void testCurrentFloor9() {
        Elevator x = this.constructorTest();
        x.setCurrentFloor(9);

        assertEquals(9, x.getCurrentFloor());
    }

    /**
     * Test setCurrentFloor and getCurrentFloor when elevator is created then
     * set to topFloor.
     */
    @Test
    public final void testCurrentFloorTopFloor() {
        Elevator x = this.constructorTest();
        x.setCurrentFloor(x.getTopFloor());

        assertEquals(x.getTopFloor(), x.getCurrentFloor());
    }

    /**
     * Test setCurrentFloor and getCurrentFloor when elevator is created then
     * set to floor 8, currentFloor is checked, then elevator is set to floor 7
     * and currentFloor is checked once more.
     */
    @Test
    public final void testCurrentFloorTwice() {
        Elevator x = this.constructorTest();

        //set current floor, check it
        x.setCurrentFloor(8);
        assertEquals(8, x.getCurrentFloor());

        //set current floor to something different, check again
        x.setCurrentFloor(7);
        assertEquals(7, x.getCurrentFloor());
    }

    /**
     * Test setDirection and getDirection when elevator is created then set to
     * UP.
     */
    @Test
    public final void testDirectionUp() {
        Elevator x = this.constructorTest();
        x.setDirection(Elevator.Direction.UP);

        assertEquals(Elevator.Direction.UP, x.getDirection());
    }

    /**
     * Test setDirection and getDirection when elevator is created then set to
     * DOWN.
     */
    @Test
    public final void testDirectionDown() {
        Elevator x = this.constructorTest();
        x.setDirection(Elevator.Direction.DOWN);

        assertEquals(Elevator.Direction.DOWN, x.getDirection());
    }

    /**
     * Test setDirection and getDirection when elevator is created then set to
     * DOWN, getDirection is checked. Then, elevator is set to UP and
     * getDirection is checked once more.
     */
    @Test
    public final void testDirectionTwice() {
        Elevator x = this.constructorTest();

        //set direction to down, check it
        x.setDirection(Elevator.Direction.DOWN);
        assertEquals(Elevator.Direction.DOWN, x.getDirection());

        //set direction to up, check again
        x.setDirection(Elevator.Direction.UP);
        assertEquals(Elevator.Direction.UP, x.getDirection());
    }

    /**
     * Test pressButton and getButtonsPressed when button 2 is pressed.
     */
    @Test
    public final void testPressButton2() {
        Elevator x = this.constructorTest();

        Set<Integer> expected = new Set1L();
        expected.add(2);

        x.pressButton(2);

        assertEquals(expected, x.getButtonsPressed());
    }

    /**
     * Test pressButton and getButtonsPressed when button topFloor is pressed.
     */
    @Test
    public final void testPressButtonTopFloor() {
        Elevator x = this.constructorTest();

        Set<Integer> expected = new Set1L();
        expected.add(x.getTopFloor());

        x.pressButton(x.getTopFloor());

        assertEquals(expected, x.getButtonsPressed());
    }

    /**
     * Test pressButton and getButtonsPressed when buttons 4 and 5 are pressed.
     */
    @Test
    public final void testPressButtonTwice() {
        Elevator x = this.constructorTest();

        Set<Integer> expected = new Set1L();
        expected.add(4);
        expected.add(5);

        x.pressButton(4);
        x.pressButton(5);

        assertEquals(expected, x.getButtonsPressed());
    }

    /**
     * Test pressButton and getButtonsPressed when buttons 2, 4, 6, 8 are
     * pressed.
     */
    @Test
    public final void testPressButtonManyTimes() {
        Elevator x = this.constructorTest();

        Set<Integer> expected = new Set1L();
        expected.add(2);
        expected.add(4);
        expected.add(6);
        expected.add(8);

        x.pressButton(8);
        x.pressButton(6);
        x.pressButton(4);
        x.pressButton(2);

        assertEquals(expected, x.getButtonsPressed());
    }

    /**
     * Test pressButton, unpressButton and getButtonsPressed when button 2 is
     * pressed then immediately unpressed.
     */
    @Test
    public final void testUnpressButtonSize1() {
        Elevator x = this.constructorTest();

        Set<Integer> expected = new Set1L(); //empty set

        x.pressButton(2);

        x.unpressButton(2);

        assertEquals(expected, x.getButtonsPressed());
    }

    /**
     * Test pressButton, unpressButton and getButtonsPressed when buttons 8 and
     * 9 are pressed then immediately unpressed.
     */
    @Test
    public final void testUnpressButtonSize2() {
        Elevator x = this.constructorTest();

        Set<Integer> expected = new Set1L(); //empty set

        x.pressButton(8);
        x.pressButton(9);

        x.unpressButton(8);
        x.unpressButton(9);

        assertEquals(expected, x.getButtonsPressed());
    }

    /**
     * Test pressButton, unpressButton and getButtonsPressed when buttons 1, 8
     * and 9 are pressed then buttons 8 and 9 are immediately unpressed.
     */
    @Test
    public final void testUnpressButtonSize3() {
        Elevator x = this.constructorTest();

        Set<Integer> expected = new Set1L();
        expected.add(1);

        x.pressButton(1);
        x.pressButton(8);
        x.pressButton(9);

        x.unpressButton(8);
        x.unpressButton(9);

        assertEquals(expected, x.getButtonsPressed());
    }

    /**
     * Test pressButton, unpressButton and getButtonsPressed when buttons 5 is
     * pressed, unpressed, then pressed again.
     */
    @Test
    public final void testPressAndUnpressButton() {
        Elevator x = this.constructorTest();

        Set<Integer> expected = new Set1L();
        expected.add(5);

        x.pressButton(5);

        x.unpressButton(5);

        x.pressButton(5);

        assertEquals(expected, x.getButtonsPressed());
    }

    /**
     * Test pressButton, unpressButton and getButtonsPressed when buttons 1 and
     * 3 are pressed, then button 3 is unpressed, then button 2 is pressed.
     */
    @Test
    public final void testPressAndUnpressButtonAgain() {
        Elevator x = this.constructorTest();

        Set<Integer> expected = new Set1L();
        expected.add(1);
        expected.add(2);

        x.pressButton(1);
        x.pressButton(3);

        x.unpressButton(3);

        x.pressButton(2);

        assertEquals(expected, x.getButtonsPressed());
    }

    /**
     * Test makeRequest and getRequests when request (8, down) is made.
     */
    @Test
    public final void testMakeRequest1() {
        Elevator x = this.constructorTest();

        Map<Integer, Set<Elevator.Direction>> expected = new Map1L();
        Set<Elevator.Direction> directionSet = new Set1L();

        directionSet.add(Elevator.Direction.UP);
        expected.add(8, directionSet);

        x.makeRequest(8, Elevator.Direction.UP);

        assertEquals(expected, x.getRequests());
    }

    /**
     * Test makeRequest and getRequests when requests (8, up) and (9, down) are
     * made.
     */
    @Test
    public final void testMakeRequest2() {
        Elevator x = this.constructorTest();

        Map<Integer, Set<Elevator.Direction>> expected = new Map1L();
        Set<Elevator.Direction> directionSet1 = new Set1L();
        Set<Elevator.Direction> directionSet2 = new Set1L();

        directionSet1.add(Elevator.Direction.UP);
        expected.add(8, directionSet1);

        directionSet2.add(Elevator.Direction.DOWN);
        expected.add(9, directionSet2);

        x.makeRequest(8, Elevator.Direction.UP);
        x.makeRequest(9, Elevator.Direction.DOWN);

        assertEquals(expected, x.getRequests());
    }

    /**
     * Test makeRequest and getRequests when requests (2, up) and (2, down) are
     * made.
     */
    @Test
    public final void testMakeRequest3() {
        Elevator x = this.constructorTest();

        Map<Integer, Set<Elevator.Direction>> expected = new Map1L();
        Set<Elevator.Direction> directionSet = new Set1L();

        directionSet.add(Elevator.Direction.UP);
        directionSet.add(Elevator.Direction.DOWN);
        expected.add(2, directionSet);

        x.makeRequest(2, Elevator.Direction.UP);
        x.makeRequest(2, Elevator.Direction.DOWN);

        assertEquals(expected, x.getRequests());
    }

    /**
     * Test makeRequest, unmakeRequest and getRequests when requests (9, up) and
     * (9, down) are made, then (9, down) is unmade.
     */
    @Test
    public final void testUnmakeRequest1() {
        Elevator x = this.constructorTest();

        Map<Integer, Set<Elevator.Direction>> expected = new Map1L();
        Set<Elevator.Direction> directionSet = new Set1L();

        directionSet.add(Elevator.Direction.UP);
        expected.add(9, directionSet);

        x.makeRequest(9, Elevator.Direction.UP);
        x.makeRequest(9, Elevator.Direction.DOWN);
        x.unmakeRequest(9, Elevator.Direction.DOWN);

        assertEquals(expected, x.getRequests());
    }

    /**
     * Test makeRequest, unmakeRequest and getRequests when request (5, up) is
     * made, then immediately unmade.
     */
    @Test
    public final void testUnmakeRequestAgain() {
        Elevator x = this.constructorTest();

        Map<Integer, Set<Elevator.Direction>> expected = new Map1L();
        Set<Elevator.Direction> directionSet = new Set1L();

        x.makeRequest(5, Elevator.Direction.UP);
        x.unmakeRequest(5, Elevator.Direction.UP);

        assertEquals(expected, x.getRequests());
    }

    /**
     * Test getTopFloor on the no-argument constructor.
     */
    @Test
    public final void testTopFloor10() {
        Elevator x = this.constructorTest();

        assertEquals(10, x.getTopFloor());
    }

    /**
     * Test getTopFloor on the topFloor argument constructor.
     */
    @Test
    public final void testTopFloor25() {
        Elevator x = this.constructorTest(25);

        assertEquals(25, x.getTopFloor());
    }

    /**
     * Test getFloorsTravelled when the elevator has travelled nowhere.
     */
    @Test
    public final void testFloorsTravelled() {
        Elevator x = this.constructorTest();

        assertEquals(0, x.getFloorsTravelled());
    }

    /**
     * Test getFloorsTravelled when the elevator has travelled from floor 1 to
     * floor 10.
     */
    @Test
    public final void testFloorsTravelledOneMove() {
        Elevator x = this.constructorTest();

        x.goToNextFloor(10);

        assertEquals(9, x.getFloorsTravelled());
    }

    /**
     * Test getFloorsTravelled when the elevator has travelled from floor 1 to
     * floor 10, then to floor 5.
     */
    @Test
    public final void testFloorsTravelledTwoMoves() {
        Elevator x = this.constructorTest();

        x.goToNextFloor(10);
        x.goToNextFloor(5);

        assertEquals(14, x.getFloorsTravelled());
    }

    /**
     * Test getActiveCommands when button 8 is pressed at floorsTravelled=0.
     */
    @Test
    public final void testActiveCommandsOneButton() {
        Elevator x = this.constructorTest();

        Map<String, Integer> expected = new Map1L();
        expected.add("8", 0);

        x.pressButton(8);

        assertEquals(expected, x.getActiveCommands());
    }

    /**
     * Test getActiveCommands when button 8 is pressed at floorsTravelled=0,
     * then immediately unpressed.
     */
    @Test
    public final void testActiveCommandsOneButtonSatisfied() {
        Elevator x = this.constructorTest();

        Map<String, Integer> expected = new Map1L();

        x.pressButton(8);
        x.unpressButton(8);

        assertEquals(expected, x.getActiveCommands());
    }

    /**
     * Test getActiveCommands when request (9, down) is made at
     * floorsTravelled=0.
     */
    @Test
    public final void testActiveCommandsOneRequest() {
        Elevator x = this.constructorTest();

        Map<String, Integer> expected = new Map1L();
        expected.add("9DOWN", 0);

        x.makeRequest(9, Elevator.Direction.DOWN);

        assertEquals(expected, x.getActiveCommands());
    }

    /**
     * Test getActiveCommands when request (9, down) is made at
     * floorsTravelled=0, then immediately unmade.
     */
    @Test
    public final void testActiveCommandsOneRequestSatisfied() {
        Elevator x = this.constructorTest();

        Map<String, Integer> expected = new Map1L();

        x.makeRequest(9, Elevator.Direction.DOWN);
        x.unmakeRequest(9, Elevator.Direction.DOWN);

        assertEquals(expected, x.getActiveCommands());
    }

    /**
     * Test getActiveCommands when button 10 is pressed and request (9, down) is
     * made.
     */
    @Test
    public final void testActiveCommandsOneButtonOneRequest() {
        Elevator x = this.constructorTest();

        Map<String, Integer> expected = new Map1L();
        expected.add("10", 0);
        expected.add("9DOWN", 0);

        x.pressButton(10);
        x.makeRequest(9, Elevator.Direction.DOWN);

        assertEquals(expected, x.getActiveCommands());
    }

    /**
     * Test getResponseTimes when button 3 is pressed at floorsTravelled=0, then
     * never satisfied (thus, nothing should be added to responseTimes).
     */
    @Test
    public final void testResponseTimesOneButton() {
        Elevator x = this.constructorTest();

        Sequence<Integer> expected = new Sequence1L<>();

        x.pressButton(3);

        assertEquals(expected, x.getResponseTimes());
    }

    /**
     * Test getResponseTimes when button 3 is pressed at floorsTravelled=0, then
     * unpressed at floorsTravelled=0.
     */
    @Test
    public final void testResponseTimesOneButtonSatisfied() {
        Elevator x = this.constructorTest();

        Sequence<Integer> expected = new Sequence1L<>();
        expected.add(expected.length(), 0);

        x.pressButton(3);
        x.unpressButton(3);

        assertEquals(expected, x.getResponseTimes());
    }
}
