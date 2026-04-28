public class Passengers {
    private int passengerId;
    private String name;
    private String phone;
    private String email;
    private String idProof;

    public Passengers(int passengerId, String name, String phone, String email, String idProof) {
        this.passengerId = passengerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.idProof = idProof;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getIdProof() {
        return idProof;
    }

    public String searchBus(String from, String to) {
        return "Searching buses from " + from + " to " + to + ".";
    }

    public String bookTicket(int[] seatNumbers) {
        return "Booking seats " + java.util.Arrays.toString(seatNumbers) + " for " + name;
    }

    public String cancelTicket(int pnrNumber) {
        return "Cancel request submitted for PNR " + pnrNumber;
    }
} 
