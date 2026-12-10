
import java.io.Serializable;

public class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    private int employeeId;
    private String employeeName;
    private String position;
    private String assignedProject;

    public Employee(int employeeId, String employeeName,
                    String position) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.position = position;
        this.assignedProject = "Not Assigned";
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getPosition() {
        return position;
    }

    public String getAssignedProject() {
        return assignedProject;
    }

    public void assignProject(String projectName) {
        this.assignedProject = projectName;
    }

    public void updatePosition(String position) {
        this.position = position;
    }

    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Position: " + position);
        System.out.println("Project: " + assignedProject);
    }
}
