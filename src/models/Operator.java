
package models;

public class Operator extends User {
    public Operator(int id, String name, String email) {
        super(id, name, email, "OPERATOR");
    }
    @Override
    public String getDashboard() { return "Operator Dashboard"; }
}