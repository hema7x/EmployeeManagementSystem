import java.util.ArrayList;

public class EmployeeManager {

    private ArrayList<Employee> employees = new ArrayList<>();

    // Add
    public void addEmployee(Employee emp) {
        employees.add(emp);
        System.out.println(" Employee added");
    }

    // View
    public void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found");
            return;
        }

        for (Employee emp : employees) {
            emp.display();
        }
    }

    // Update
    public void updateEmployee(int id, String newName, double newSalary) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                emp.setName(newName);
                emp.setSalary(newSalary);
                System.out.println(" Employee updated");
                return;
            }
        }
        System.out.println("Employee not found");
    }

    // Delete
    public void deleteEmployee(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                employees.remove(emp);
                System.out.println(" Employee deleted");
                return;
            }
        }
        System.out.println(" Employee not found");
    }
}