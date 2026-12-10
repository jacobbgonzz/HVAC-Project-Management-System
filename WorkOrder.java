
import java.io.Serializable;

public class WorkOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    private int workOrderId;
    private String description;
    private String assignedEmployee;
    private String projectName;
    private String status;

    public WorkOrder(int workOrderId, String description,
                     String projectName) {
        this.workOrderId = workOrderId;
        this.description = description;
        this.projectName = projectName;
        this.assignedEmployee = "Not Assigned";
        this.status = "Pending";
    }

    public int getWorkOrderId() {
        return workOrderId;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getAssignedEmployee() {
        return assignedEmployee;
    }

    public void assignEmployee(String employeeName) {
        this.assignedEmployee = employeeName;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public void displayWorkOrder() {
        System.out.println("Work Order ID: " + workOrderId);
        System.out.println("Description: " + description);
        System.out.println("Project: " + projectName);
        System.out.println("Assigned Employee: " + assignedEmployee);
        System.out.println("Status: " + status);
    }
}

