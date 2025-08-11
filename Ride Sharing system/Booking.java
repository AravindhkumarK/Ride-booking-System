public class Booking {
    private Rider rider;
    private Driver driver;
    private String pickup;
    private String drop;
    private String status;

    public Booking(Rider rider, Driver driver, String pickup, String drop) {
        this.rider = rider;
        this.driver = driver;
        this.pickup = pickup;
        this.drop = drop;
        this.status = "PENDING";
    }

    public Rider getRider() {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public String getPickup() {
        return pickup;
    }

    public String getDrop() {
        return drop;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return "Booking: " + rider.getName() + " Driver Name: " + driver.getName() +
               " From: " + pickup + " To: " + drop;
    }
}
