import java.util.Scanner;

public class EmployeeManagementSystem {
    static class Employee{
        private String name;
        public Employee(String name){
            this.name = name;
        }
    }
    static void main(){
        Employee emp[] = new Employee[10];
        emp[0] = new Employee("Subhanshu");
        emp[1] = new Employee("Sumit");
        emp[2] = new Employee("Gaurav");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter new Employee");

        String name = sc.nextLine();
        Employee newEmp = new Employee(name);
        emp[3] = newEmp;
    }

}
