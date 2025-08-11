public class Driver {
    private int id;
    private String name;
    private String location;
    private boolean isAvailable;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public Driver(int id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.isAvailable = true;  // Initialize as available
    }

    public String toString() {
        return "Driver: " + name + "ID: " + id + ", Location: " + location + ", Available: " + isAvailable;
    }
}
