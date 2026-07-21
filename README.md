# Employee Management System

A clean, beginner-friendly Java console application built using Object-Oriented Programming (OOP) principles and clean coding standards. This application provides a complete solution for managing employee records, tracking statistics, searching, updating, and deleting employees with robust validation and neat ASCII table formatting.

---

## Features

- **Main Menu Navigation**: Intuitive numbered menu-driven interface.
- **Add Employee**: Create new employee records with input validation.
- **Department Selection**: Preset department choices (`IT`, `HR`, `Sales`, `Finance`, `Marketing`) to avoid typing errors.
- **Alphabetical Sorting**: Employee records are automatically sorted alphabetically by name.
- **Tabular Data Display**: Clean ASCII formatted table rendering using aligned columns.
- **Search Capabilities**: Flexible searching by unique Employee ID or partial/full Name.
- **Single Field Updates**: Submenu allowing users to update specific fields one at a time.
- **Safe Deletion**: Confirmation prompt (`Y/N`) before removing an employee.
- **Employee Statistics**: Real-time analytics dashboard displaying:
  - Total employee count
  - Number of unique departments
  - Latest joined employee
  - Department with the highest number of employees
- **Graceful Error Handling**: Input validation for empty values, duplicate IDs, invalid email format (`@` and `.`), and non-numeric menu choices.

---

## Project Structure

```
Employee Management System/
│
├── src/
│   ├── Employee.java          # Model class representing employee attributes
│   ├── EmployeeService.java   # Business logic layer managing employee data
│   ├── InputValidator.java    # Validation methods for input checking
│   ├── ConsoleUI.java         # User interface, menu rendering, and table formatting
│   └── Main.java              # Application entry point
│
└── README.md                  # Project documentation
```

---

## How to Run

### Running via VS Code / Antigravity Extension

1. Open [Main.java](file:///c:/Users/HemangKalavadiya/Documents/Projects/Coding%20Best%20Practices/src/Main.java) in the editor.
2. Click the **Run** or **Debug** button above the `public static void main` method provided by the Java Extension Pack.
3. Alternatively, press **`F5`** or **`Ctrl + F5`** to launch directly.

### Running via VS Code Tasks

1. Press `Ctrl + Shift + B` to compile the project.
2. Press `Ctrl + Shift + P`, search for **`Tasks: Run Task`**, and select **`Run Java App`**.

### Running via Terminal / Command Line

1. Open your terminal or command prompt in the project root directory.
2. Compile all Java source files:
   ```bash
   javac -d bin src/*.java
   ```
3. Run the compiled application:
   ```bash
   java -cp bin Main
   ```

---

## Best Practices Used

1. **Single Responsibility Principle (SRP)**:
   - `Employee.java`: Focuses strictly on data representation.
   - `EmployeeService.java`: Encapsulates business rules and data manipulation.
   - `InputValidator.java`: Handles input validation logic.
   - `ConsoleUI.java`: Manages presentation and console I/O.
   - `Main.java`: Starts the application loop.

2. **Clean & Readable Code**:
   - Short, focused methods (< 25 lines per method).
   - Descriptive variable and method names (`isValidEmail`, `getDepartmentWithHighestEmployees`).
   - Plain standard Java syntax without overly complex streams or lambdas, making it easy to explain in interviews.

3. **Robust Input Handling**:
   - Safe `Scanner` reading preventing buffer mismatch bugs when parsing numbers.
   - Comprehensive validation before adding or updating records.

4. **Neat ASCII UI**:
   - Standardized table layout and aligned columns.

---

## Future Improvements

- **Database / File Persistence**: Integrate File I/O or SQLite database to persist employee records across sessions.
- **Advanced Filtering**: Filter employees by department or designation.
- **Role-Based Authorization**: Add admin and manager role permissions for editing employee records.
- **Export Reports**: Export employee data and statistics to CSV or PDF files.
