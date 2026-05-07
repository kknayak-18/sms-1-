package models;

//OOP: Inheritance
public class Admin extends User {
 public Admin(int id, String name, String email) {
     super(id, name, email, "ADMIN");
 }
 @Override
 public String getDashboard() { return "Admin Dashboard"; }
}