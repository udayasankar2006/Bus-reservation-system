public class Route {
    private int routeId;
    private String source;
    private String destination;
    private String[] stops;
    private int distanceKm;
    private int durationHrs;

    public Route(int routeId, String source, String destination, String[] stops, int distanceKm, int durationHrs) {
        this.routeId = routeId;
        this.source = source;
        this.destination = destination;
        this.stops = stops;
        this.distanceKm = distanceKm;
        this.durationHrs = durationHrs;
    }

    public int getRouteId() {
        return routeId;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getDistanceKm() {
        return distanceKm;
    }

    public int getDurationHrs() {
        return durationHrs;
    }

    public double getFare() {
        return distanceKm * 1.25;
    }

    public String getSchedules() {
        return "Route " + routeId + ": " + source + " -> " + destination + ".";
    }
}
