//Name: Bess Edudzi Doe-Dartey
//Index Number: 22482413
//Question Number: 3
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
