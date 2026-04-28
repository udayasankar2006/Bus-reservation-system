public class Schedule {
    private int scheduleId;
    private int busId;
    private int routeId;
    private String departureTime;
    private String arrivalTime;
    private double fare;

    public Schedule(int scheduleId, int busId, int routeId, String departureTime, String arrivalTime, double fare) {
        this.scheduleId = scheduleId;
        this.busId = busId;
        this.routeId = routeId;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.fare = fare;
    }

    public int getScheduleId() {
        return scheduleId;
    }

    public int getBusId() {
        return busId;
    }

    public int getRouteId() {
        return routeId;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public double getFare() {
        return fare;
    }

    public boolean getAvailability(int availableSeats) {
        return availableSeats > 0;
    }

    public boolean isExpired(String currentTime) {
        return currentTime.compareTo(departureTime) > 0;
    }
} 
