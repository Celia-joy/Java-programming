package OOP;

public class Main {
    public static void main (String[] args){
        Person p1 = new Person("Celia", 16);

        Student s1 = new Student ("Jenny", 17, 101, "Java");

        Teacher1 t1 = new Teacher1("Larissa", 40, 201, "Java", 2000000);
        Teacher1 t2 = new Teacher1("Damascene", 50, 202, "DSA", 1000000);

        School1 sc1 = new School1("Rwanda Coding Academy");

        Department d1 = new Department("Computer Science");

        // Add people to the school
        sc1.addPerson(p1);
        sc1.addPerson(s1);
        sc1.addPerson(t1);
        sc1.addPerson(t2);

// Add employees to the department
        d1.addEmployee(t1);
        d1.addEmployee(t2);

        // TEST 1: Display all school members
        System.out.println("\n===== SCHOOL MEMBERS =====");
        sc1.displayAllPeople();

        // TEST 2: Conduct training
        System.out.println("\n===== TRAINING SESSION =====");
        sc1.conductTraining();

        // TEST 3: Display department employees
        System.out.println("\n===== DEPARTMENT EMPLOYEES =====");
        d1.displayAllEmployee();

        // TEST 4: Calculate individual salaries
        System.out.println("\n===== INDIVIDUAL SALARIES =====");
        System.out.println("Larissa's salary: " + t1.calculateSalary());
        System.out.println("Damascene's salary: " + t2.calculateSalary());

        // TEST 5: Calculate total salaries
        System.out.println("\n===== TOTAL DEPARTMENT SALARIES =====");
        System.out.println("Total: " + d1.calculateTotalSalaries());

        // TEST 6: Check object types
        System.out.println("\n===== TYPE CHECKING =====");
        System.out.println("Is Alice a Student? " + (s1 instanceof Student));
        System.out.println("Is Alice trainable? " + (s1 instanceof Trainable1));
        System.out.println("Is Alex trainable? " + (p1 instanceof Trainable1));
        System.out.println("Is John an Employee1? " + (t1 instanceof Employee1));
    }
}
