/**
 * Employee model class representing an employee in the system.
 */
public class Employee implements Comparable<Employee> {

    private String id;
    private String name;
    private String email;
    private String department;
    private String designation;
    private String joiningDate;

    public Employee(String id, String name, String email, String department, String designation, String joiningDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.designation = designation;
        this.joiningDate = joiningDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(String joiningDate) {
        this.joiningDate = joiningDate;
    }

    @Override
    public int compareTo(Employee other) {
        return this.name.compareToIgnoreCase(other.getName());
    }
}
