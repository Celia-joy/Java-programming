package OOP;

interface Trainable {
    void train();
}


abstract class Employee implements Trainable {
    public String name;
    public double salary;

    abstract public void calculateSalary();
    public void train(){
        System.out.println("Train all the employees.");
    }

}

class Teacher extends Employee {
    @Override
    public void calculateSalary(){
        System.out.println("OOP.Teacher's salary is 1M per month");
    }
    public void teach(){
        System.out.println("OOP.Teacher teaches well");
    }
}

public class EXs{
    public static void main(String[] args){
        Teacher t1 = new Teacher();
        t1.calculateSalary();
        t1.train();
        t1.teach();

        Employee t2 = new Teacher();
        t2.calculateSalary();
        ((Teacher) t2).teach();
        t2.train();

    }
}

