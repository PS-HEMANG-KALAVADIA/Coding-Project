import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Handles console menu rendering, user interaction, and data display.
 */
public class ConsoleUI {

    private static final String TABLE_HEADER_FORMAT = "%-8s %-15s %-12s %-15s %-10s%n";
    private static final String TABLE_ROW_FORMAT = "%-8s %-15s %-12s %-15s %-10s%n";
    private static final String TABLE_LINE = "---------------------------------------------------------------";

    private final EmployeeService service;
    private final Scanner scanner;

    public ConsoleUI() {
        this.service = new EmployeeService();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = readInt("Enter choice (1-7): ");
            System.out.println();
            switch (choice) {
                case 1:
                    handleAddEmployee();
                    break;
                case 2:
                    handleViewEmployees();
                    break;
                case 3:
                    handleSearchEmployee();
                    break;
                case 4:
                    handleUpdateEmployee();
                    break;
                case 5:
                    handleDeleteEmployee();
                    break;
                case 6:
                    handleEmployeeStatistics();
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using Employee Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 7.");
                    break;
            }
            System.out.println();
        }
    }

    private void displayMainMenu() {
        System.out.println("====================================");
        System.out.println(" EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("====================================");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Employee Statistics");
        System.out.println("7. Exit");
        System.out.println("====================================");
    }

    private void handleAddEmployee() {
        System.out.println("--- Add New Employee ---");
        String id = readValidId();
        String name = readValidName();
        String email = readValidEmail();
        String department = selectDepartment();
        String designation = readString("Enter Designation: ");
        String joiningDate = readValidJoiningDate();

        Employee emp = new Employee(id, name, email, department, designation, joiningDate);
        service.addEmployee(emp);
        System.out.println("\nEmployee added successfully!");
    }

    private String readValidId() {
        while (true) {
            String id = readString("Enter Employee ID: ");
            if (InputValidator.isValidId(id, service)) {
                return id.trim();
            }
        }
    }

    private String readValidName() {
        while (true) {
            String name = readString("Enter Name: ");
            if (InputValidator.isValidName(name)) {
                return name.trim();
            }
        }
    }

    private String readValidEmail() {
        while (true) {
            String email = readString("Enter Email: ");
            if (InputValidator.isValidEmail(email)) {
                return email.trim();
            }
        }
    }

    private String readValidJoiningDate() {
        while (true) {
            String date = readString("Enter Joining Date (e.g., DD-MM-YY): ");
            if (InputValidator.isValidJoiningDate(date)) {
                return date.trim();
            }
        }
    }

    private String selectDepartment() {
        System.out.println("Select Department:");
        System.out.println("1. IT");
        System.out.println("2. HR");
        System.out.println("3. Sales");
        System.out.println("4. Finance");
        System.out.println("5. Marketing");

        while (true) {
            int choice = readInt("Enter choice (1-5): ");
            switch (choice) {
                case 1:
                    return "IT";
                case 2:
                    return "HR";
                case 3:
                    return "Sales";
                case 4:
                    return "Finance";
                case 5:
                    return "Marketing";
                default:
                    System.out.println("Invalid selection. Please choose 1 to 5.");
            }
        }
    }

    private void handleViewEmployees() {
        List<Employee> list = service.getAllEmployeesSorted();
        printEmployeeTable(list);
    }

    private void printEmployeeTable(List<Employee> list) {
        if (list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println(TABLE_LINE);
        System.out.printf(TABLE_HEADER_FORMAT, "ID", "Name", "Department", "Designation", "Joined");
        System.out.println(TABLE_LINE);
        for (Employee emp : list) {
            System.out.printf(TABLE_ROW_FORMAT,
                    emp.getId(), emp.getName(), emp.getDepartment(), emp.getDesignation(), emp.getJoiningDate());
        }
        System.out.println(TABLE_LINE);
    }

    private void handleSearchEmployee() {
        System.out.println("Search by:");
        System.out.println("1. Employee ID");
        System.out.println("2. Employee Name");
        int choice = readInt("Enter choice (1-2): ");
        if (choice == 1) {
            handleSearchById();
        } else if (choice == 2) {
            handleSearchByName();
        } else {
            System.out.println("Invalid option.");
        }
    }

    private void handleSearchById() {
        String id = readString("Enter Employee ID to search: ");
        Employee emp = service.searchById(id);
        if (emp != null) {
            printEmployeeTable(Arrays.asList(emp));
        } else {
            System.out.println("No employee found with ID: " + id);
        }
    }

    private void handleSearchByName() {
        String name = readString("Enter Employee Name to search: ");
        List<Employee> results = service.searchByName(name);
        printEmployeeTable(results);
    }

    private void handleUpdateEmployee() {
        String id = readString("Enter Employee ID to update: ");
        Employee emp = service.searchById(id);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        displayUpdateSubmenu();
        int choice = readInt("Select field to update (1-5): ");
        if (choice < 1 || choice > 5) {
            System.out.println("Invalid choice. Update cancelled.");
            return;
        }

        String newValue = getNewValueForUpdate(choice);
        service.updateEmployeeField(emp, choice, newValue);
        System.out.println("\nEmployee details updated successfully!");
    }

    private void displayUpdateSubmenu() {
        System.out.println("\nSelect field to update:");
        System.out.println("1. Name");
        System.out.println("2. Email");
        System.out.println("3. Department");
        System.out.println("4. Designation");
        System.out.println("5. Joining Date");
    }

    private String getNewValueForUpdate(int choice) {
        switch (choice) {
            case 1:
                return readValidName();
            case 2:
                return readValidEmail();
            case 3:
                return selectDepartment();
            case 4:
                return readString("Enter new Designation: ").trim();
            case 5:
                return readValidJoiningDate();
            default:
                return "";
        }
    }

    private void handleDeleteEmployee() {
        String id = readString("Enter Employee ID to delete: ");
        Employee emp = service.searchById(id);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        String confirm = readString("\nDelete " + emp.getId() + "? (Y/N): ");
        if (confirm.equalsIgnoreCase("Y")) {
            service.deleteEmployee(id);
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private void handleEmployeeStatistics() {
        System.out.println("====================================");
        System.out.println(" EMPLOYEE STATISTICS");
        System.out.println("====================================");
        System.out.println("Total Employees                   : " + service.getTotalEmployees());
        System.out.println("Number of Departments             : " + service.getUniqueDepartmentCount());

        Employee latest = service.getLatestJoinedEmployee();
        String latestName = (latest != null) ? latest.getName() + " (" + latest.getId() + ")" : "None";
        System.out.println("Latest Joined Employee            : " + latestName);
        System.out.println("Department with Highest Employees : " + service.getDepartmentWithHighestEmployees());
        System.out.println("====================================");
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
