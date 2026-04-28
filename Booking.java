public class Booking {
    private int pnr;
    private int passengerId;
    private int scheduleId;
    private int[] seats;
    private double fare;
    private String status;
    private String boardingPass;

    public Booking(int pnr, int passengerId, int scheduleId, int[] seats) {
        this.pnr = pnr;
        this.passengerId = passengerId;
        this.scheduleId = scheduleId;
        this.seats = seats;
        this.status = "PENDING";
    }

    public int getPnr() {
        return pnr;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public int getScheduleId() {
        return scheduleId;
    }

    public String getStatus() {
        return status;
    }

    public String getBoardingPass() {
        return boardingPass;
    }

    public int[] getSeats() {
        return seats;
    }

    public String getSeatList() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < seats.length; i++) {
            builder.append(seats[i]);
            if (i < seats.length - 1) {
                builder.append(", ");
            }
        }
        return builder.toString();
    }

    public void confirm() {
        this.status = "CONFIRMED";
        this.fare = seats.length * 320.0;
    }

    public void cancel() {
        this.status = "CANCELLED";
        this.fare = 0.0;
    }

    public void generateBoardingPass(Route route, Bus bus, Schedule schedule, Passengers passenger) {
        this.boardingPass = "PNR:" + pnr + " | " + passenger.getName() + " | " + route.getSource() + "->" + route.getDestination() + " | Bus " + bus.getBusNumber() + " | Departure " + schedule.getDepartureTime();
    }
} 
