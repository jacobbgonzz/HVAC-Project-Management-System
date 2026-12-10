
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static Scanner input = new Scanner(System.in);

    static ArrayList<Project> projects = new ArrayList<>();
    static ArrayList<Employee> employees = new ArrayList<>();
    static ArrayList<WorkOrder> workOrders = new ArrayList<>();
    static ArrayList<Material> materials = new ArrayList<>();
    static ArrayList<Equipment> equipmentList = new ArrayList<>();

    public static void main(String[] args) {

        projects.add(new Project(
            101, "Walmart Refrigeration Remodel",
            "Mission, TX", "In Progress"));

        Employee employee = new Employee(
            201, "John Smith", "HVAC Technician");

        employee.assignProject("Walmart Refrigeration Remodel");
        employees.add(employee);

        WorkOrder order = new WorkOrder(
            301, "Replace Condenser A",
            "Walmart Refrigeration Remodel");

        order.assignEmployee("John Smith");
        workOrders.add(order);

        materials.add(new Material(
            401, "Copper Tubing", 20,
            "Walmart Refrigeration Remodel"));

        equipmentList.add(new Equipment(
            501, "Heatcraft Condenser",
            "Walmart Refrigeration Remodel"));

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("HVAC PROJECT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Project");
            System.out.println("2. View All Projects");
            System.out.println("3. Search Project");
            System.out.println("4. Update Project Status");
            System.out.println("5. View All Employees");
            System.out.println("6. View All Work Orders");
            System.out.println("7. View All Materials");
            System.out.println("8. View All Equipment");
            System.out.println("9. Update Work Order Status");
            System.out.println("10. Add Employee");
            System.out.println("11. Assign Employee to Project");
            System.out.println("12. Add Work Order");
            System.out.println("13. Assign Work Order to Employee");
            System.out.println("14. Add Material");
            System.out.println("15. Update Material Quantity");
            System.out.println("16. Add Equipment");
            System.out.println("17. Update Equipment Status");
            System.out.println("18. Search Work Order");
            System.out.println("19. Exit");
            System.out.print("Enter your choice: ");

            choice = readNumber();

            switch (choice) {

                case 1:
                    addProject();
                    break;

                case 2:
                    viewProjects();
                    break;

                case 3:
                    searchProject();
                    break;

                case 4:
                    updateProject();
                    break;

                case 5:
                    viewEmployees();
                    break;

                case 6:
                    viewWorkOrders();
                    break;

                case 7:
                    viewMaterials();
                    break;

                case 8:
                    viewEquipment();
                    break;

                case 9:
                    updateWorkOrder();
                    break;

                case 10:
                    addEmployee();
                    break;

                case 11:
                    assignEmployee();
                    break;

                case 12:
                    addWorkOrder();
                    break;

                case 13:
                    assignWorkOrder();
                    break;

                case 14:
                    addMaterial();
                    break;

                case 15:
                    updateMaterial();
                    break;

                case 16:
                    addEquipment();
                    break;

                case 17:
                    updateEquipment();
                    break;

                case 18:
                    searchWorkOrder();
                    break;

                case 19:
                    System.out.println("Exiting system.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 19);

        input.close();
    }

    // Input validation

    public static int readNumber() {

        while (!input.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            input.nextLine();
        }

        int number = input.nextInt();
        input.nextLine();

        return number;
    }

    // Project management

    public static Project findProject(String name) {

        for (Project project : projects) {
            if (project.getProjectName().equalsIgnoreCase(name)) {
                return project;
            }
        }

        return null;
    }

    public static void addProject() {

        System.out.print("Enter project name: ");
        String name = input.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Project name cannot be empty.");
            return;
        }

        if (findProject(name) != null) {
            System.out.println("Project already exists.");
            return;
        }

        System.out.print("Enter project location: ");
        String location = input.nextLine();

        int id = 101 + projects.size();

        projects.add(new Project(
            id, name, location, "Pending"));

        System.out.println("Project added successfully.");
        System.out.println("Project ID: " + id);
    }

    public static void viewProjects() {

        for (Project project : projects) {
            project.displayProject();
            System.out.println("------------------------");
        }
    }

    public static void searchProject() {

        System.out.print("Enter project name: ");
        String name = input.nextLine();

        Project project = findProject(name);

        if (project != null) {
            project.displayProject();
        } else {
            System.out.println("Project not found.");
        }
    }

    public static void updateProject() {

        System.out.print("Enter project name: ");
        String name = input.nextLine();

        Project project = findProject(name);

        if (project != null) {

            System.out.print("Enter new project status: ");
            project.updateStatus(input.nextLine());

            System.out.println("Project status updated.");

        } else {
            System.out.println("Project not found.");
        }
    }

    // Employee management

    public static Employee findEmployee(String name) {

        for (Employee employee : employees) {
            if (employee.getEmployeeName().equalsIgnoreCase(name)) {
                return employee;
            }
        }

        return null;
    }

    public static void addEmployee() {

        System.out.print("Enter employee name: ");
        String name = input.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Employee name cannot be empty.");
            return;
        }

        if (findEmployee(name) != null) {
            System.out.println("Employee already exists.");
            return;
        }

        System.out.print("Enter job position: ");
        String position = input.nextLine();

        int id = 201 + employees.size();

        employees.add(new Employee(id, name, position));

        System.out.println("Employee added successfully.");
        System.out.println("Employee ID: " + id);
    }

    public static void viewEmployees() {

        for (Employee employee : employees) {
            employee.displayEmployee();
            System.out.println("------------------------");
        }
    }

    public static void assignEmployee() {

        System.out.print("Enter employee name: ");
        Employee employee = findEmployee(input.nextLine());

        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("Enter project name: ");
        Project project = findProject(input.nextLine());

        if (project == null) {
            System.out.println("Project not found.");
            return;
        }

        employee.assignProject(project.getProjectName());

        System.out.println("Employee assigned successfully.");
    }

    // Work order management

    public static WorkOrder findWorkOrder(int id) {

        for (WorkOrder order : workOrders) {
            if (order.getWorkOrderId() == id) {
                return order;
            }
        }

        return null;
    }

    public static void addWorkOrder() {

        System.out.print("Enter work order description: ");
        String description = input.nextLine();

        System.out.print("Enter project name: ");
        Project project = findProject(input.nextLine());

        if (project == null) {
            System.out.println("Project not found.");
            return;
        }

        int id = 301 + workOrders.size();

        workOrders.add(new WorkOrder(
            id, description, project.getProjectName()));

        System.out.println("Work order created.");
        System.out.println("Work Order ID: " + id);
    }

    public static void viewWorkOrders() {

        for (WorkOrder order : workOrders) {
            order.displayWorkOrder();
            System.out.println("------------------------");
        }
    }

    public static void searchWorkOrder() {

        System.out.print("Enter work order ID: ");
        WorkOrder order = findWorkOrder(readNumber());

        if (order != null) {
            order.displayWorkOrder();
        } else {
            System.out.println("Work order not found.");
        }
    }

    public static void updateWorkOrder() {

        System.out.print("Enter work order ID: ");
        WorkOrder order = findWorkOrder(readNumber());

        if (order == null) {
            System.out.println("Work order not found.");
            return;
        }

        System.out.print("Enter new status: ");
        order.updateStatus(input.nextLine());

        System.out.println("Work order status updated.");
    }

    public static void assignWorkOrder() {

        System.out.print("Enter work order ID: ");
        WorkOrder order = findWorkOrder(readNumber());

        if (order == null) {
            System.out.println("Work order not found.");
            return;
        }

        System.out.print("Enter employee name: ");
        Employee employee = findEmployee(input.nextLine());

        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        order.assignEmployee(employee.getEmployeeName());

        System.out.println("Work order assigned successfully.");
    }

    // Material management

    public static void addMaterial() {

        System.out.print("Enter material name: ");
        String name = input.nextLine();

        System.out.print("Enter quantity: ");
        int quantity = readNumber();

        if (quantity < 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        System.out.print("Enter project name: ");
        Project project = findProject(input.nextLine());

        if (project == null) {
            System.out.println("Project not found.");
            return;
        }

        int id = 401 + materials.size();

        materials.add(new Material(
            id, name, quantity, project.getProjectName()));

        System.out.println("Material added successfully.");
        System.out.println("Material ID: " + id);
    }

    public static void viewMaterials() {

        for (Material material : materials) {
            material.displayMaterial();
            System.out.println("------------------------");
        }
    }

    public static void updateMaterial() {

        System.out.print("Enter material ID: ");
        int id = readNumber();

        for (Material material : materials) {

            if (material.getMaterialId() == id) {

                System.out.print("Enter new quantity: ");
                int quantity = readNumber();

                if (quantity < 0) {
                    System.out.println("Invalid quantity.");
                    return;
                }

                material.updateQuantity(quantity);

                System.out.println("Material quantity updated.");
                return;
            }
        }

        System.out.println("Material not found.");
    }

    // Equipment management

    public static void addEquipment() {

        System.out.print("Enter equipment name: ");
        String name = input.nextLine();

        System.out.print("Enter project name: ");
        Project project = findProject(input.nextLine());

        if (project == null) {
            System.out.println("Project not found.");
            return;
        }

        int id = 501 + equipmentList.size();

        equipmentList.add(new Equipment(
            id, name, project.getProjectName()));

        System.out.println("Equipment added successfully.");
        System.out.println("Equipment ID: " + id);
    }

    public static void viewEquipment() {

        for (Equipment equipment : equipmentList) {
            equipment.displayEquipment();
            System.out.println("------------------------");
        }
    }

    public static void updateEquipment() {

        System.out.print("Enter equipment ID: ");
        int id = readNumber();

        for (Equipment equipment : equipmentList) {

            if (equipment.getEquipmentId() == id) {

                System.out.print("Enter new equipment status: ");
                equipment.updateStatus(input.nextLine());

                System.out.println("Equipment status updated.");
                return;
            }
        }

        System.out.println("Equipment not found.");
    }
}
