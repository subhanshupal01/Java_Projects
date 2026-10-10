public class Employee {
    private final int employeeID;
    private String name;
    private int age;
    private String department;
    private int salary;
    public Employee(int employeeID, String name, int age, String department, int salary) {
        this.employeeID = employeeID;
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }
    public int getEmployeeID() {
        return employeeID;
    }
    public String getName() {
        return name;
    }
    public int  getAge() {
        return age;
    }
    public String getDepartment() {
        return department;
    }
    public int getSalary() {
        return salary;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    public void setSalary(int salary){
        this.salary = salary;
    }

}
