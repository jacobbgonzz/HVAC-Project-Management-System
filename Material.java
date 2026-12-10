
import java.io.Serializable;

public class Material implements Serializable {

    private static final long serialVersionUID = 1L;

    private int materialId;
    private String materialName;
    private int quantity;
    private String projectName;

    public Material(int materialId, String materialName,
                    int quantity, String projectName) {
        this.materialId = materialId;
        this.materialName = materialName;
        this.quantity = quantity;
        this.projectName = projectName;
    }

    public int getMaterialId() {
        return materialId;
    }

    public String getMaterialName() {
        return materialName;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getProjectName() {
        return projectName;
    }

    public void updateQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Invalid quantity.");
        }
    }

    public void displayMaterial() {
        System.out.println("Material ID: " + materialId);
        System.out.println("Material Name: " + materialName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Project: " + projectName);
    }
}
