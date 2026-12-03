package OOP;

class Teacher1 extends Employee1 implements Trainable1{
    private String subject;
    private double basicSalary;

    public Teacher1 (String name, int age, int employeeId, String subject, double basicSalary){
        super(name, age, employeeId);
        this.basicSalary = basicSalary;
        this.subject = subject;
    }

    public String getSubject(){
        return subject;
    }

    public void setSubject(String subject){
        this.subject = subject;
    }

    public double getBasicSalary(){
        return basicSalary;
    }

    @Override
    public double calculateSalary(){
        return basicSalary + (0.15 * basicSalary);
    }

    @Override
    public void train(){
        System.out.println("Teacher is participating in professional training");
    }

    @Override
    public void displayEmployeeInfo(){
        super.displayEmployeeInfo();
        System.out.println(
                "EmployeeId: " + getEmployeeId() +
                "Basic salary: " + basicSalary +
                "Subject: " + getSubject());
    }

    @Override
    public void showTrainingInfo(){
        System.out.println("Teacher must complete their professional training");
    }
}