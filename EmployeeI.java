public abstract class EmployeeI {

    private String name;
    private String id;
    private double salary;

    public EmployeeI(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public String showDetails(){
        return "Employee Name: " + name + "\n"
                + "Employee Id: " + id + "\n"
                + "Salary: " + salary;
    }

    @Override
    public String toString() {
        return showDetails();
    }
}
