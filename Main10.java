
import java.util.ArrayList;

class Employee {
    private int employeeId;
    private String employeeName;

    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    int getEmployeeId() {
        return employeeId;
    }

    String getEmployeeName() {
        return employeeName;
    }
}

class Project {
    private String projectName;
    private int duration;
    private String status;

    Project(String projectName, int duration, String status) {
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
    }

    String getProjectName() {
        return projectName;
    }

    void displayProject() {
        System.out.println("Project: " + projectName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Status: " + status);
    }
}

class Team {
    private ArrayList<Employee> employees = new ArrayList<>();

    void addEmployee(Employee employee) {
        for (Employee e : employees) {
            if (e.getEmployeeId() == employee.getEmployeeId()) {
                System.out.println("Employee already allocated!");
                return;
            }
        }

        employees.add(employee);
        System.out.println(employee.getEmployeeName() +
                           " allocated successfully!");
    }

    void displayTeam() {
        for (Employee e : employees) {
            System.out.println(
                e.getEmployeeId() + " - " + e.getEmployeeName()
            );
        }
    }
}

class ProjectManager extends Employee {
    ProjectManager(int id, String name) {
        super(id, name);
    }

    void displayManager() {
        System.out.println("Project Manager: " +
                           getEmployeeName());
    }
}

public class Main10 {
    public static void main(String[] args) {

        Project project = new Project(
            "Online Banking System", 6, "In Progress"
        );

        ProjectManager manager =
            new ProjectManager(101, "Rahul");

        Employee e1 = new Employee(102, "Priya");
        Employee e2 = new Employee(103, "Kiran");
        Employee e3 = new Employee(104, "Sneha");

        Team team = new Team();

        team.addEmployee(e1);
        team.addEmployee(e2);
        team.addEmployee(e3);

        // Trying to add the same employee again
        team.addEmployee(e1);

        System.out.println("\nProject Allocation Report");

        project.displayProject();

        manager.displayManager();

        System.out.println("\nTeam Members:");
        team.displayTeam();
    }
}
