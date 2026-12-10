
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Project> projects = new ArrayList<>();

        projects.add(new Project(
            101, "Walmart Refrigeration Remodel",
            "Mission, TX", "In Progress"));

        Employee employee = new Employee(
            201, "John Smith", "HVAC Technician");

        employee.assignProject("Walmart Refrigeration Remodel");

        WorkOrder workOrder = new WorkOrder(
            301, "Replace Condenser A",
            "Walmart Refrigeration Remodel");

        workOrder.assignEmployee(employee.getEmployeeName());

        Material material = new Material(
            401, "Copper Tubing", 20,
            "Walmart Refrigeration Remodel");

        Equipment equipment = new Equipment(
            501, "Heatcraft Condenser",
            "Walmart Refrigeration Remodel");

        int choice;

        do {
            System.out.println("\nHVAC PROJECT MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add Project");
            System.out.println("2. View All Projects");
            System.out.println("3. Search Project");
            System.out.println("4. Update Project Status");
            System.out.println("5. View Employee");
            System.out.println("6. View Work Order");
            System.out.println("7. View Materials");
            System.out.println("8. View Equipment");
            System.out.println("9. Update Work Order Status");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a number.");
                input.nextLine();
                choice = 0;
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter project name: ");
                    String name = input.nextLine();

                    System.out.print("Enter location: ");
                    String location = input.nextLine();

                    int id = 101 + projects.size();

                    projects.add(new Project(
                        id, name, location, "Pending"));

                    System.out.println("Project added successfully.");
                    break;

                case 2:
                    for (Project project : projects) {
                        project.displayProject();
                        System.out.println("----------------");
                    }
                    break;

                case 3:
                    System.out.print("Enter project name: ");
                    String search = input.nextLine();

                    boolean found = false;

                    for (Project project : projects) {
                        if (project.getProjectName()
                                .equalsIgnoreCase(search)) {
                            project.displayProject();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Project not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter project name: ");
                    String updateName = input.nextLine();

                    boolean updated = false;

                    for (Project project : projects) {
                        if (project.getProjectName()
                                .equalsIgnoreCase(updateName)) {

                            System.out.print("Enter new status: ");
                            project.updateStatus(input.nextLine());

                            System.out.println("Status updated.");
                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Project not found.");
                    }
                    break;

                case 5:
                    employee.displayEmployee();
                    break;

                case 6:
                    workOrder.displayWorkOrder();
                    break;

                case 7:
                    material.displayMaterial();
                    break;

                case 8:
                    equipment.displayEquipment();
                    break;

                case 9:
                    System.out.print("Enter new work order status: ");
                    workOrder.updateStatus(input.nextLine());
                    System.out.println("Work order status updated.");
                    break;

                case 10:
                    System.out.println("Exiting system.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 10);

        input.close();
    }
}

