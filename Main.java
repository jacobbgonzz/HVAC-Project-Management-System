
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Project project = new Project(
            101, "Walmart Refrigeration Remodel",
            "Mission, TX", "In Progress");

        Employee employee = new Employee(
            201, "John Smith", "HVAC Technician");

        employee.assignProject(project.getProjectName());

        WorkOrder workOrder = new WorkOrder(
            301, "Replace Condenser A",
            project.getProjectName());

        workOrder.assignEmployee(employee.getEmployeeName());

        Material material = new Material(
            401, "Copper Tubing", 20,
            project.getProjectName());

        Equipment equipment = new Equipment(
            501, "Heatcraft Condenser",
            project.getProjectName());

        int choice;

        do {
            System.out.println("\nHVAC PROJECT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. View Project");
            System.out.println("2. View Employee");
            System.out.println("3. View Work Order");
            System.out.println("4. View Materials");
            System.out.println("5. View Equipment");
            System.out.println("6. Update Project Status");
            System.out.println("7. Update Work Order Status");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    project.displayProject();
                    break;

                case 2:
                    employee.displayEmployee();
                    break;

                case 3:
                    workOrder.displayWorkOrder();
                    break;

                case 4:
                    material.displayMaterial();
                    break;

                case 5:
                    equipment.displayEquipment();
                    break;

                case 6:
                    System.out.print("Enter new project status: ");
                    project.updateStatus(input.nextLine());
                    System.out.println("Project status updated.");
                    break;

                case 7:
                    System.out.print("Enter new work order status: ");
                    workOrder.updateStatus(input.nextLine());
                    System.out.println("Work order status updated.");
                    break;

                case 8:
                    System.out.println("Exiting system.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 8);

        input.close();
    }
}
