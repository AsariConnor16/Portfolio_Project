# Portfolio Project

## Summary

This component models the behavior of an elevator by modeling the current floor,
current direction (up or down), active commands, response times, and total floors
travelled. Each elevator can be instantiated with a user-specified number of floors,
and can travel to any integer floor between 1 and the top floor. It is capable of
handling any combination of user inputs and choosing an efficient path of travel,
ensuring all buttons pressed by users are satisfied. The elevator also keeps
track of response times and floors travelled, which can be used to evaluate its efficiency.
The elevator provides two different algorithms of finding the next floor to which
to travel, both of which have advantages over the other. Clients can decide freely
which algorithm to use, and are encouraged to take advantage of the efficiency
metrics in making that decision. Below are descriptions of the information the
elevator stores throughout the course of its operation.

- **Active commands** are defined as unsatisfied buttons pressed or requests.
- **Button press** represents when a person standing inside the elevator presses a
button on the button panel, thus telling the elevator to take them to that floor.
- **Request** represents when a person standing outside the elevator presses an arrow
(up or down), thus requesting that the elevator take them in that direction.
- **Floors travelled** represents the total number of floors travelled of the elevator
since the moment it was instantiated.
- **Response times** represents the number of floors travelled between a command being
made and being satisfied. A response time of 10 means that the elevator travelled
10 floors in between a certain command being made and being satisfied.

Throughout operation, the elevator looks at its current state and evaluates the next
floor to which it should travel, then it travels to that floor and removes any active
commands that are now satisfied. That process is then repeated.

## Find Next Floor Algorithms

Briefly mentioned before, this component provides two different algorithms for
evaluating the next floor to which the elevator should travel. Named after
buildings on Ohio State University's campus where the elevators actually behave
these ways, the two implementations are **Statehouse** and **Archer**. The only difference
between these implementations is their behavior when there are no active commands.

### Statehouse Implementation
**No active commands:**
Stays on current floor.

**Otherwise:**
Finds the closest floor in the direction the elevator is currently travelling
where there is a button press or request in the same direction. If no such floor
exists, find the farthest floor in the direction currently travelling where there
is a request in the opposite direction. If again no such floor is found, reverses
the direction of the elevator and restarts the above algorithm.

### Archer Implementation
**No active commands:**
Returns to floor 1.

**Otherwise:**
Behaves exactly the same as Statehouse implementation.


So, which implementation is more efficient? The answer is that it depends.
The Archer implementation is effectively guessing that the next place it should be
is floor 1, which, in most buildings, is a reasonable guess. When that guess is
correct, the response time for an Archer elevator is faster, because the elevator
is already on floor 1 when floor 1 is requested, whereas the Statehouse elevator
must travel there after the request is made. However, if that guess is incorrect
and the next floor requested is NOT floor 1, then the Archer elevator wasted energy
travelling to floor 1 when it didn't need to, and it might also have a slower
response time than the Statehouse elevator depending on where the floor requested
is.

Often, the average response time of one elevator is better than the other, but has
more variance (indicating inconsistency). Similarly, one elevator usually has more
floors travelled (indicating wasted energy). The 'more efficient' elevator is
determined by what the input is, and what your definition of efficiency is.

## Use Cases

### Main Program
The main method, provided in the `src/` folder, allows the user to interactively model
the behavior of an elevator using the Statehouse implementation. (code can also be
easily modified to use the Archer implementation) The user can enter any number
(greater than 1) for the number of floors, and can press any buttons and make any
requests, then observe how the elevator responds to such inputs.

### Diagnostics
The diagnostics file, also provided in the `src/` folder, allows the user the compare
the behavior of two elevators, one using Statehouse implementation and the other
using Archer. Just like the main method, the user can choose the number of floors
and enter any combination of button presses and requests. Both elevators receive
the same inputs, and the user can observe how they behave. When the user chooses
to end the program, the average and variance of the response times are computed
and displayed to the user, as well as the total number of floors travelled. Clients
can use this as a way to test different inputs and choose which elevator they prefer
for their usage, based on the efficiency stats and their personal needs.
