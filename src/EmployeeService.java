import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Business logic service class managing employee records.
 */
public class EmployeeService {

    private final List<Employee> employeeList;

    public EmployeeService() {
        this.employeeList = new ArrayList<>();
        loadSampleData();
    }

    private void loadSampleData() {
        employeeList.add(new Employee("EMP101", "Rahul Shah", "rahul@company.com", "IT", "Developer", "12-06-24"));
        employeeList.add(new Employee("EMP102", "Sneha Patel", "sneha@company.com", "HR", "Recruiter", "03-02-25"));
    }

    public boolean addEmployee(Employee employee) {
        return employeeList.add(employee);
    }

    public List<Employee> getAllEmployeesSorted() {
        List<Employee> sortedList = new ArrayList<>(employeeList);
        Collections.sort(sortedList);
        return sortedList;
    }

    public boolean isIdExists(String id) {
        return searchById(id) != null;
    }

    public Employee searchById(String id) {
        for (Employee emp : employeeList) {
            if (emp.getId().equalsIgnoreCase(id.trim())) {
                return emp;
            }
        }
        return null;
    }

    public List<Employee> searchByName(String name) {
        List<Employee> results = new ArrayList<>();
        String query = name.trim().toLowerCase();
        for (Employee emp : employeeList) {
            if (emp.getName().toLowerCase().contains(query)) {
                results.add(emp);
            }
        }
        return results;
    }

    public void updateEmployeeField(Employee emp, int fieldChoice, String newValue) {
        switch (fieldChoice) {
            case 1:
                emp.setName(newValue);
                break;
            case 2:
                emp.setEmail(newValue);
                break;
            case 3:
                emp.setDepartment(newValue);
                break;
            case 4:
                emp.setDesignation(newValue);
                break;
            case 5:
                emp.setJoiningDate(newValue);
                break;
            default:
                break;
        }
    }

    public boolean deleteEmployee(String id) {
        Employee emp = searchById(id);
        if (emp != null) {
            return employeeList.remove(emp);
        }
        return false;
    }

    public int getTotalEmployees() {
        return employeeList.size();
    }

    public int getUniqueDepartmentCount() {
        List<String> departments = new ArrayList<>();
        for (Employee emp : employeeList) {
            String dept = emp.getDepartment();
            if (!departments.contains(dept)) {
                departments.add(dept);
            }
        }
        return departments.size();
    }

    public Employee getLatestJoinedEmployee() {
        if (employeeList.isEmpty()) {
            return null;
        }
        return employeeList.get(employeeList.size() - 1);
    }

    public String getDepartmentWithHighestEmployees() {
        if (employeeList.isEmpty()) {
            return "N/A";
        }
        List<String> depts = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();

        for (Employee emp : employeeList) {
            String dept = emp.getDepartment();
            int index = depts.indexOf(dept);
            if (index == -1) {
                depts.add(dept);
                counts.add(1);
            } else {
                counts.set(index, counts.get(index) + 1);
            }
        }

        int maxCount = -1;
        String topDept = "N/A";
        for (int i = 0; i < depts.size(); i++) {
            if (counts.get(i) > maxCount) {
                maxCount = counts.get(i);
                topDept = depts.get(i);
            }
        }
        return topDept;
    }
}
