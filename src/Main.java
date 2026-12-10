
public class Main {

    public static void main(String[] args) {

        System.out.println("HVAC Project Management System");
        System.out.println("==============================");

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
        workOrder.updateStatus("In Progress");

        Material material = new Material(
            401, "Copper Tubing", 20,
            project.getProjectName());

        Equipment equipment = new Equipment(
            501, "Heatcraft Condenser",
            project.getProjectName());

        equipment.updateStatus("Installed");

        System.out.println("\n--- Project Information ---");
        project.displayProject();

        System.out.println("\n--- Employee Information ---");
        employee.displayEmployee();

        System.out.println("\n--- Work Order Information ---");
        workOrder.displayWorkOrder();

        System.out.println("\n--- Material Information ---");
        material.displayMaterial();

        System.out.println("\n--- Equipment Information ---");
        equipment.displayEquipment();
    }
}
