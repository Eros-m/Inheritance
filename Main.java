public class Main {

    public static void main(String[] args) {
        
        EmployeeI e1 = new Manager("Sisa", "M001", 35000, 15);
        EmployeeI e2 = new Manager("Maria Clara", "M002", 40000, 20);
        EmployeeI e3 = new Manager("Ibarra", "M003", 30000, 10);

        System.out.println("-------MANAGER LIST-------");
        System.out.println();

        System.out.println("Manager 1");
        System.out.println(e1);

        System.out.println();

        System.out.println("Manager 2");
        System.out.println(e2);

        System.out.println();

        System.out.println("Manager 3");
        System.out.println(e3);
    }

}
