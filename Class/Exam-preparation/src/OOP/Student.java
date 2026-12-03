package OOP;

class Student extends Person implements Trainable1 {
    private int studentId;
    private String course;

    public Student(String name, int age, int studentId, String course){
        super(name, age);
        this.studentId = studentId;
        this.course = course;
    }
    public int getStudentId(){
        return studentId;
    }
    public String getCourse(){
        return course;
    }
    public void setCourse(String course){
        this.course = course;
    }
    @Override
    public void displayInfo(){
        System.out.println("Name: " + getName() +
                        "Age: " + getAge() +
                        "StudentId: " + getStudentId() +
                        "Course:" + getCourse());
    }

    @Override
    public void train(){
        System.out.println("Student is participating in academic training.");
    }

    @Override
    public void showTrainingInfo(){
        System.out.println("Students have access to academic training");
    }
}