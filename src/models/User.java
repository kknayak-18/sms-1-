package models;

//OOP: Encapsulation
public class User {
 private int id;
 private String name;
 private String email;
 private String role;

 public User(int id, String name, String email, String role) {
     this.id    = id;
     this.name  = name;
     this.email = email;
     this.role  = role;
 }

 public int    getId()    { return id; }
 public String getName()  { return name; }
 public String getEmail() { return email; }
 public String getRole()  { return role; }

 // OOP: Polymorphism
 public String getDashboard() { return "Dashboard"; }

 public String toJson() {
     return "{\"id\":" + id + ",\"name\":\"" + name +
            "\",\"email\":\"" + email + "\",\"role\":\"" + role + "\"}";
 }
}