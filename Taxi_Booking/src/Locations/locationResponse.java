package Locations;

public class locationResponse {
    public String customerName;
    boolean isAvailable;
    public char pickUp;
    public char dropOff;
    public int fair;
    public String driverName;
    public int totalDistance;

    public locationResponse(String customerName, char pickUp, char dropOff, int fair, String driverName, int totalDistance) {
        this.customerName=customerName;
        this.isAvailable = true;
        this.pickUp = pickUp;
        this.dropOff = dropOff;
        this.fair = fair;
        this.driverName = driverName;
        this.totalDistance = totalDistance;
    }
}
