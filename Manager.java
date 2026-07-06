public class Manager extends EmployeeI{

    private int teamSize;

    public Manager(String name, String id, double salary, int teamSize) {
        super(name, id, salary);
        this.teamSize = teamSize;
    }

    @Override
    public String showDetails() {
        return super.showDetails() +
               "\nTeam Size: " + teamSize;
    }
}
