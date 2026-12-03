package OOP;
import java.util.ArrayList;

class Department {
    private String departmentName;
    private ArrayList<Employee1> employees;

    public Department(String departmentName) {
        this.departmentName = departmentName;
        employees = new ArrayList<>();
    }

    public void addEmployee(Employee1 employee){
        employees.add(employee);
    }


    public void displayAllEmployee(){
        for (Employee1 employee : employees){
            employee.displayEmployeeInfo();
        }
    }

    public double calculateTotalSalaries(){
        double total = 0;
        for(Employee1 employee : employees){
            total += employee.calculateSalary();
        }
        return total;
    }
}