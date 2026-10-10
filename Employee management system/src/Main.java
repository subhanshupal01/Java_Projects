import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ArrayList to store employees
        ArrayList<Employee> employees = new ArrayList<>();

        int choice;
        do {
            // Menu
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {

                // Input employee data
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

//                check duplicate id
                boolean idExists = false;
                for (Employee emp : employees) {
                    if (emp.getEmployeeID() == id) {
                        idExists = true;
                        break;
                    }
                }

                if (idExists) {
                    System.out.println("Employee ID already exists!");
                } else {
                    System.out.print("Enter Employee Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Employee Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Department: ");
                    sc.nextLine();
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    int salary = sc.nextInt();

                    System.out.println("------------------------------------------------");
                    System.out.println("Employee added successfully!");
                    System.out.println("------------------------------------------------");

//                    stores value
                    Employee emp = new Employee(id, name, age, department, salary);

                    // Add employee to ArrayList
                    employees.add(emp);

                }
            } else if (choice == 2) {
                if (employees.isEmpty()) {
                    System.out.println("\nNo employee found!! ");
                } else {
                    for (Employee emp : employees) {
                        System.out.println("------------------------------------------------");
                        System.out.println("\nEmployee ID: " + emp.getEmployeeID());
                        System.out.println("Employee Name: " + emp.getName());
                        System.out.println("Employee Age: " + emp.getAge());
                        System.out.println("Department: " + emp.getDepartment());
                        System.out.println("Salary: " + emp.getSalary());
                        System.out.println("------------------------------------------------");
                    }
                }
            } else if (choice == 3) {
                System.out.print("Enter employeeID to search: ");
                int searchID = sc.nextInt();

                boolean found = false;
                for (Employee emp : employees) {
                    if (emp.getEmployeeID() == searchID) {
                        System.out.println("------------------------------------------------");
                        System.out.println("\nEmployee ID: " + emp.getEmployeeID());
                        System.out.println("Employee Name: " + emp.getName());
                        System.out.println("Employee Age: " + emp.getAge());
                        System.out.println("Department: " + emp.getDepartment());
                        System.out.println("Salary: " + emp.getSalary());
                        System.out.println("------------------------------------------------");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("\nNo such employee with ID: " + searchID);
                }
            } else if (choice == 4) {

                System.out.println("Enter employeeID to update details: ");
                int updateID = sc.nextInt();

                boolean found = false;
                for (Employee emp : employees) {
                    if (emp.getEmployeeID() == updateID) {
                        found = true;
                        System.out.println("\nEmployee ID: " + emp.getEmployeeID());
                        System.out.println("Employee Name: " + emp.getName());
                        System.out.println("Employee Age: " + emp.getAge());
                        System.out.println("Department: " + emp.getDepartment());
                        System.out.println("Salary: " + emp.getSalary());
                        System.out.println("------------------------------------------------");
                        System.out.println("Enter updated details: ");
                        System.out.println("------------------------------------------------");
                        System.out.println("\nEnter new name: ");
                        sc.nextLine();
                        String newName = sc.nextLine();
                        emp.setName(newName);
                        System.out.println("Enter new age: ");
                        int newAge = sc.nextInt();
                        emp.setAge(newAge);
                        System.out.println("Enter new department: ");
                        sc.nextLine();
                        String newDepartment = sc.nextLine();
                        emp.setDepartment(newDepartment);
                        System.out.println("Enter new salary: ");
                        int newSalary = sc.nextInt();
                        emp.setSalary(newSalary);

                        System.out.println("details updated successfully!");
//                        updated details
                        System.out.println("------------------------------------------------");
                        System.out.println("Updated details! ");
                        System.out.println("\nEmployee ID: " + emp.getEmployeeID());
                        System.out.println("Employee Name: " + emp.getName());
                        System.out.println("Employee Age: " + emp.getAge());
                        System.out.println("Department: " + emp.getDepartment());
                        System.out.println("Salary: " + emp.getSalary());
                        System.out.println("------------------------------------------------");
                        break;
                    }
                }
                if (!found) {
                    System.out.println("\nNo such employee with ID: " + updateID);
                }

            } else if (choice == 5) {
                System.out.println("Enter employeeID to delete: ");
                int deleteID = sc.nextInt();
                boolean found = false;
                Iterator<Employee> iterator = employees.iterator();
                while (iterator.hasNext()) {
                    Employee emp = iterator.next();

                    if (emp.getEmployeeID() == deleteID) {
                        iterator.remove();

                        System.out.println("------------------------------------------------");
                        System.out.println(deleteID + " deleted successfully!");
                        System.out.println("------------------------------------------------");

                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("\nNo such employee with ID: " + deleteID);
                }
            } else if (choice == 6) {
                System.out.println("------------------------------------------------");
                System.out.println("Thank you for using employee management system!");
                System.out.println("------------------------------------------------");
                break;
            }
        } while (choice != 6);
    }

}