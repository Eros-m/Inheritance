public abstract class Employee {
    
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String toString(){
        return "Employee Name: " + name;
    }

    public abstract double calculateSalary();
}
