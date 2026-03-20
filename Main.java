import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        EmployeeManager manager = new EmployeeManager();

        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            System.out.print("Choose: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = input.nextDouble();

                    manager.addEmployee(new Employee(id, name, salary));
                    break;

                case 2:
                    manager.viewEmployees();
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int uid = input.nextInt();
                    input.nextLine();

                    System.out.print("New Name: ");
                    String newName = input.nextLine();

                    System.out.print("New Salary: ");
                    double newSalary = input.nextDouble();

                    manager.updateEmployee(uid, newName, newSalary);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = input.nextInt();
                    manager.deleteEmployee(did);
                    break;

                case 5:
                    System.out.println(" Exiting...");
                    return;

                default:
                    System.out.println(" Invalid choice");
            }
        }
    }
}