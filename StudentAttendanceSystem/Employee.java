public class Employee extends Person {

    private String designation;

    public Employee(String id, String name, String department,
                    String designation) {

        super(id, name, department);

        this.designation = designation;
    }

    public String getDesignation() {
        return designation;
    }

    @Override
    public String getPersonType() {
        return "Employee";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Designation: " + designation;
    }
}