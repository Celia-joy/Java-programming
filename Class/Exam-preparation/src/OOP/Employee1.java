package OOP;

abstract class Employee1 extends Person {
    private int employeeId;

    public Employee1 (String name, int age, int employeeId){
        super(name, age);
        this.employeeId = employeeId;
    }

    public int getEmployeeId(){
        return employeeId;
    }

    public abstract double calculateSalary();

    public void displayEmployeeInfo(){
        System.out.println("Name: " + getName() +
                           "Age: " + getAge() +
                           "EmployeeId: " + getEmployeeId());
    }
}