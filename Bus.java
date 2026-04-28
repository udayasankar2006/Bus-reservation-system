public class Bus {
    private int busId;
    private int busNumber;
    private String type;
    private int totalSeats;
    private boolean[] seatMap;

    public Bus(int busId, int busNumber, String type, int totalSeats) {
        this.busId = busId;
        this.busNumber = busNumber;
        this.type = type;
        this.totalSeats = totalSeats;
        this.seatMap = new boolean[totalSeats];
    }

    public int getBusId() {
        return busId;
    }

    public int getBusNumber() {
        return busNumber;
    }

    public String getType() {
        return type;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public String getSeatMap() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < seatMap.length; i++) {
            builder.append(i + 1).append(seatMap[i] ? "-X" : "-O");
            if (i < seatMap.length - 1) {
                builder.append(", ");
            }
        }
        return builder.toString();
    }

    public int getAvailableSeats() {
        int count = 0;
        for (boolean seat : seatMap) {
            if (!seat) {
                count++;
            }
        }
        return count;
    }

    public boolean assignSeat(int seatNumber) {
        if (seatNumber < 1 || seatNumber > totalSeats) {
            return false;
        }
        if (seatMap[seatNumber - 1]) {
            return false;
        }
        seatMap[seatNumber - 1] = true;
        return true;
    }

    public boolean freeSeat(int seatNumber) {
        if (seatNumber < 1 || seatNumber > totalSeats) {
            return false;
        }
        if (!seatMap[seatNumber - 1]) {
            return false;
        }
        seatMap[seatNumber - 1] = false;
        return true;
    }
}
