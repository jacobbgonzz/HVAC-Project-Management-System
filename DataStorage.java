
import java.io.*;
import java.util.ArrayList;

public class DataStorage {

    private static final String FILE_NAME = "hvac_data.dat";

    public static void saveData(
            ArrayList<Project> projects,
            ArrayList<Employee> employees,
            ArrayList<WorkOrder> workOrders,
            ArrayList<Material> materials,
            ArrayList<Equipment> equipmentList) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_NAME))) {

            output.writeObject(projects);
            output.writeObject(employees);
            output.writeObject(workOrders);
            output.writeObject(materials);
            output.writeObject(equipmentList);

            System.out.println("Data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving data: "
                    + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static boolean loadData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return false;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(file))) {

            ArrayList<Project> projects =
                (ArrayList<Project>) input.readObject();

            ArrayList<Employee> employees =
                (ArrayList<Employee>) input.readObject();

            ArrayList<WorkOrder> workOrders =
                (ArrayList<WorkOrder>) input.readObject();

            ArrayList<Material> materials =
                (ArrayList<Material>) input.readObject();

            ArrayList<Equipment> equipment =
                (ArrayList<Equipment>) input.readObject();

            Main.projects = projects;
            Main.employees = employees;
            Main.workOrders = workOrders;
            Main.materials = materials;
            Main.equipmentList = equipment;

            System.out.println("Saved data loaded successfully.");

            return true;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error loading data: "
                    + e.getMessage());

            return false;
        }
    }
}
