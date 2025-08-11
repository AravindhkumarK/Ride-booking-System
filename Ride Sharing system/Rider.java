public class Rider {
    private String name;
    private String contact;

    public Rider(String name, String contact) {
        this.name = name;
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public String toString() {
        return "Rider: " + name + ", Contact: " + contact;
    }
}
