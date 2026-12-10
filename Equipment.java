
import java.io.Serializable;

public class Equipment implements Serializable {

    private static final long serialVersionUID = 1L;

    private int equipmentId;
    private String equipmentName;
    private String projectName;
    private String status;

    public Equipment(int equipmentId, String equipmentName,
                     String projectName) {
        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.projectName = projectName;
        this.status = "Pending Installation";
    }

    public int getEquipmentId() {
        return equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getStatus() {
        return status;
    }

    public String getProjectName() {
        return projectName;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public void displayEquipment() {
        System.out.println("Equipment ID: " + equipmentId);
        System.out.println("Equipment Name: " + equipmentName);
        System.out.println("Project: " + projectName);
        System.out.println("Status: " + status);
    }
}
