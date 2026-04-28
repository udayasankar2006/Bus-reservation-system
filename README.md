# Bus Reservation System

## Problem Statement

Build a console-based bus reservation system in Java that lets a user search route details, view available bus seats, book tickets, and cancel bookings. The program should maintain seat availability and show a boarding pass for confirmed reservations.

## Approach / Logic Used

- The application uses separate classes to represent routes, buses, schedules, passengers, bookings, and cancellation policies.
- A predefined route, bus, and schedule are created in `Main.java`.
- The program collects passenger details and then displays a simple passenger menu.
- The passenger can search the route, view available seats, book seats, and cancel an existing confirmed booking.
- Seat selection is validated before confirming the booking.
- On successful booking, the system generates a boarding pass string and displays the selected seat numbers.
- If a booking is cancelled, the booked seats are released back to the bus.

## Files Included

- `Main.java` - contains the menu-driven console interface and the application flow.
- `Route.java` - stores route details like source, destination, distance, and travel time.
- `Bus.java` - tracks bus information, seat map, seat assignment, and freeing seats.
- `Schedule.java` - stores schedule details such as departure time, arrival time, and fare.
- `Passengers.java` - stores passenger details and provides helper methods for ticket actions.
- `Booking.java` - stores booking details, status, fare calculation, and boarding pass generation.
- `CancelPolicy.java` - stores cancellation policy rules and can calculate refund percentage.

## How to Run the Code

1. Open the folder in VS Code or any Java IDE.
2. Make sure you have JDK installed.
3. Compile all Java files.

```powershell
javac *.java
```

4. Run the application.

```powershell
java Main
```

5. Follow the console instructions:
   - Enter your name, phone number, email, and ID proof number.
   - Choose from the menu:
     1. Search route
     2. View bus seats
     3. Book ticket
     4. Cancel ticket
     5. Exit

6. To book seats, enter the number of seats and the seat numbers separated by spaces.
7. To cancel a booking, choose option `4` after booking has been confirmed.

## Important Notes

- The program uses a single fixed route and bus instance.
- Seat numbers are 1-based, and the seat map displays `O` for open seats and `X` for booked seats.
- Fare is calculated as `distanceKm * 1.25` for the route and `320.0` per seat in the booking confirmation.
- Only one booking can be confirmed at a time in this version of the application.

## Example Usage

```text
Welcome to the bus reservation System
Enter your name: Ravi
Enter your phone number: 9876543210
Enter your email: ravi@example.com
Enter your ID proof number: ABC123

____Passenger Menu___
1. Search route
2. View bus seats
3. Book ticket
4. Cancel ticket
5. Exit
Choose an option: 1
Route 101: thandalam -> Avadi.
Distance: 240 km
Travel time: 4 hours
Estimated fare: Rs 300.0
```

This README is written to explain the project clearly, show how the application works, and provide exact execution steps for evaluation.