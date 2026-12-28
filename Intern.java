package Polymorphism;
//Name: Eyiram Kofi Ashiagbor
//SID : 22470134
// question 3: Polymorphism - Intern

public class Intern extends Employee {
    public static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
    
}
