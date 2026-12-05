import components.sequence.Sequence;
import components.sequence.Sequence1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

public class Diagnostics {
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();

        Sequence<Elevator> elevators = modelBehavior();
        Elevator e1 = elevators.remove(0);
        Elevator e2 = elevators.remove(0);

        Sequence<Integer> e1RT = e1.getResponseTimes();
        Sequence<Integer> e2RT = e2.getResponseTimes();

        String e1Avg = String.format("%.3f", findAverage(e1RT));
        String e2Avg = String.format("%.3f", findAverage(e2RT));
        String e1Var = String.format("%.3f", findVariance(e1RT));
        String e2Var = String.format("%.3f", findVariance(e2RT));

        out.println("-----------Response Time Diagnostics-----------");
        out.println("             Avg        Variance");
        out.println("Statehouse: " + e1Avg + "         " + e1Var);
        out.println("Archer:     " + e2Avg + "         " + e2Var);

        out.println("-----------Floors Travelled Diagnostics-----------");
        out.println("Statehouse:          " + e1.getFloorsTravelled());
        out.println("Archer:              " + e2.getFloorsTravelled());

        out.close();
    }

    /**
     * Simulataneously models the behavior of elevators {@code e1} and
     * {@code e2} (one using original implementation and the other using Archer
     * implemention). Allows the user to interactively model behavior by
     * choosing which buttons to press and requests to make.
     *
     * @returns e1 and e2 contained in a Sequence<Elevator>
     */
    public static Sequence<Elevator> modelBehavior() {
        SimpleReader in = new SimpleReader1L(); //initialize input and output streams
        SimpleWriter out = new SimpleWriter1L();

        out.println("\nLet's simultaneously model 2 elevators!");
        out.println("How many floors would you like the elevators to have?");
        int top = Integer.parseInt(in.nextLine());
        Elevator e1 = new Elevator2(top);
        Elevator e2 = new Elevator2(top);

        String input = "";
        //loop until the user indicates that they want to stop
        while (!input.equals("no")) {
            out.println("\n---e1 CURRENT STATE---");
            out.println(e1.toString()); //print the current state of e1
            out.println("\n---e2 CURRENT STATE---");
            out.println(e2.toString() + "\n"); //print the current state of e2

            //allow the user to press 0 or more buttons, as many as they choose
            boolean pressingButtons = true;
            while (pressingButtons) {
                out.println(
                        "What button would you like to press? (enter 0 for no buttons)");
                int button = Integer.parseInt(in.nextLine());
                if (button == 0) {
                    //if the user entered 0, stop prompting for more buttons
                    pressingButtons = false;
                } else {
                    //otherwise, add that button to the Set of buttons pressed
                    e1.pressButton(button);
                    e2.pressButton(button);
                }
            }

            //allow the user to make 0 or more requests, as many as they choose
            boolean makingRequests = true;
            while (makingRequests) {
                out.println(
                        "What floor would you like to request (enter 0 for no requests)");
                int floor = Integer.parseInt(in.nextLine());
                if (floor == 0) {
                    //if the user entered 0, stop prompting for more requests
                    makingRequests = false;
                } else {
                    //otherwise, ask the user for the direction
                    //then add the {floor,direction} pair to the map of requests
                    out.println("What direction would you like to request?");
                    String direction = in.nextLine();
                    if (direction.equals("up")) {
                        e1.makeRequest(floor, Elevator.Direction.UP);
                        e2.makeRequest(floor, Elevator.Direction.UP);
                    } else {
                        e1.makeRequest(floor, Elevator.Direction.DOWN);
                        e2.makeRequest(floor, Elevator.Direction.DOWN);
                    }
                }
            }

            //print the active buttons pressed and requests stored in the elevator
            out.println("Here are the active buttons and requests");
            out.println("--e1--");
            out.println("e1 Active buttons: " + e1.getButtonsPressed());
            out.println("e1 Active Requests: " + e1.getRequests());
            out.println("--e2--");
            out.println("e2 Active buttons: " + e2.getButtonsPressed());
            out.println("e2 Active Requests: " + e2.getRequests());

            out.println("\nModeling elevator behavior . . .");

            //evaluate the next floor to which the elevator will travel and print
            //it to the user
            int e1nextFloor = e1.getCurrentFloor();
            int e2nextFloor = e2.getCurrentFloor();

            e1nextFloor = e1.findNextFloor();
            e2nextFloor = e2.findNextFloorArcher();

            //move the elevator to previously evaluated nextFloor, then
            //print the new active buttons pressed and requests again
            //(they will have changed)
            e1.goToNextFloor(e1nextFloor);
            out.println("e1 will travel " + e1.getDirection() + " to floor "
                    + e1nextFloor);
            out.println("e1 is now at floor " + e1.getCurrentFloor());
            out.println("e1 Active buttons: " + e1.getButtonsPressed());
            out.println("e1 Active requests: " + e1.getRequests());

            e2.goToNextFloor(e2nextFloor);
            out.println("\ne2 will travel " + e2.getDirection() + " to floor "
                    + e2nextFloor);
            out.println("e2 is now at floor " + e2.getCurrentFloor());
            out.println("e2 Active buttons: " + e2.getButtonsPressed());
            out.println("e2 Active requests: " + e2.getRequests());

            //ask if the user would like to continue modeling the elevator
            out.println(
                    "Would you like to continue modeling the elevator? [yes/no]");
            input = in.nextLine();
        }
        out.close();
        in.close();

        //return both elevators in a Sequence
        Sequence<Elevator> returnMe = new Sequence1L<Elevator>();
        returnMe.add(0, e1);
        returnMe.add(1, e2);
        return returnMe;
    }

    /**
     * Computes the average of a Sequence of Integer.
     *
     * @param seq
     *            the sequence of which to compute the average
     * @return the average of the sequence
     */
    private static double findAverage(Sequence<Integer> seq) {
        double average = 0;
        for (Integer next : seq) {
            average += next;
        }
        average /= (double) seq.length();
        return average;
    }

    /**
     * Computes the variance of a Sequence of Integer.
     *
     * @param seq
     *            the sequence of which to compute the variance
     * @return the variance of the sequence
     */
    private static double findVariance(Sequence<Integer> seq) {
        double var = 0;
        double average = findAverage(seq);

        for (Integer next : seq) {
            var += Math.pow(average - next, 2);
        }
        var /= (double) seq.length();
        return var;
    }
}
