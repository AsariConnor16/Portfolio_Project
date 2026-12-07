public class Elevator2Test extends ElevatorTest {

    @Override
    protected final Elevator2 constructorTest() {
        return new Elevator2();
    }

    @Override
    protected final Elevator2 constructorTest(int topFloor) {
        return new Elevator2(topFloor);
    }
}
