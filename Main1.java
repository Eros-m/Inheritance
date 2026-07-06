public class Main1 {

    public static void main(String[] args) {
        
        Employee emp1 = new FullTimeEmployee("Jenny", 30000);
        Employee emp2 = new PartTimeEmployee("John", 80, 250);

        System.out.println("FULL-TIME");
        System.out.println(emp1);
        System.out.println("Salary: " + emp1.calculateSalary());

        System.out.println();

        System.out.println("PART-TIME");
        System.out.println(emp2);
        System.out.println("Salary: " + emp2.calculateSalary());
    }

}
