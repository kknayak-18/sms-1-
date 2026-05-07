package models;

public class EndUser extends User {
    public EndUser(int id, String name, String email) {
        super(id, name, email, "USER");
    }
    @Override
    public String getDashboard() { return "User Dashboard"; }
}