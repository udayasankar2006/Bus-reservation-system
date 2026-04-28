import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Route route = new Route(101, "thandalam", "Avadi", new String[] {"Stop 1", "Stop 2"}, 240, 4);
        Bus bus = new Bus(11, 5682, "AC", 40);
        Schedule schedule = new Schedule(301, bus.getBusId(), route.getRouteId(), "08:00", "12:00", 320.0);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the bus reservation System");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter your phone number: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Enter your email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter your ID proof number: ");
        String idProof = scanner.nextLine().trim();

        Passengers passenger = new Passengers(501, name, phone, email, idProof);
        Booking booking = null;

        while (true) {
            System.out.println("\n____Passenger Menu___");
            System.out.println("1. Search route");
            System.out.println("2. View bus seats");
            System.out.println("3. Book ticket");
            System.out.println("4. Cancel ticket");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            String input = scanner.nextLine().trim();

            if (input.equals("1")) {
                System.out.println(route.getSchedules());
                System.out.println("Distance: " + route.getDistanceKm() + " km");
                System.out.println("Travel time: " + route.getDurationHrs() + " hours");
                System.out.println("Estimated fare: Rs " + route.getFare());
            } 
            else if (input.equals("2")) {
                System.out.println("Bus " + bus.getBusNumber() + " (" + bus.getType() + ")");
                System.out.println("Seat map: " + bus.getSeatMap());
                System.out.println("Available seats: " + bus.getAvailableSeats());
            } 
            else if (input.equals("3")) {
                if (booking != null && "CONFIRMED".equals(booking.getStatus())) {
                    System.out.println("You already have a confirmed booking: " + booking.getSeatList());
                    continue;
                }
                System.out.print("How many seats would you like to book? ");
                int seatCount = Integer.parseInt(scanner.nextLine().trim());
                int[] seats = new int[seatCount];
                System.out.print("Enter seat numbers separated by spaces: ");
                String[] seatStrings = scanner.nextLine().split("\\s+");
                boolean allAssigned = true;
                for (int i = 0; i < seatCount; i++) {
                    seats[i] = Integer.parseInt(seatStrings[i]);
                    if (!bus.assignSeat(seats[i])) {
                        allAssigned = false;
                        System.out.println("Seat " + seats[i] + " is not available.");
                        break;
                    }
                }
                if (!allAssigned) {
                    for (int j = 0; j < seatCount; j++) {
                        if (seats[j] > 0) {
                            bus.freeSeat(seats[j]);
                        }
                    }
                    System.out.println("Booking failed");
                    continue;
                }


                booking = new Booking(1000 + seats[0], passenger.getPassengerId(), schedule.getScheduleId(), seats);
                booking.confirm();
                booking.generateBoardingPass(route, bus, schedule, passenger);
                System.out.println("Booking confirmed for " + passenger.getName());
                System.out.println("Seats: " + booking.getSeatList());
                System.out.println("Boarding pass: " + booking.getBoardingPass());
            } 
            else if (input.equals("4")) {
                if (booking == null || !"CONFIRMED".equals(booking.getStatus())) {
                    System.out.println("No confirmed booking");
                    continue;
                }
                booking.cancel();
                for (int seat : booking.getSeats()) {
                    bus.freeSeat(seat);
                }
                System.out.println("Your booking has been cancelled.");
            } else if (input.equals("5")) {
                System.out.println("Thank you for using the bus reservation System.");
                break;
            } else {
                System.out.println("Invalid option. Please choose 1-5.");
            }
        }

        scanner.close();
    }
}   