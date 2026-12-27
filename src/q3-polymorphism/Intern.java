// Name: Ralph Caesar Johnson Jnr.
// Student ID: 22479745
// Question 3: Polymorphism

public class Intern extends Employee {

    public Intern(String name, String staffId) {

        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {

        return "Intern";
    }
}