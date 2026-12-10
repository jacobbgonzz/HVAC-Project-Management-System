
import java.io.Serializable;

public class Project implements Serializable {

    private static final long serialVersionUID = 1L;

    private int projectId;
    private String projectName;
    private String location;
    private String status;

    public Project(int projectId, String projectName,
                   String location, String status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.location = location;
        this.status = status;
    }

    public int getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public void displayProject() {
        System.out.println("Project ID: " + projectId);
        System.out.println("Project Name: " + projectName);
        System.out.println("Location: " + location);
        System.out.println("Status: " + status);
    }
}

