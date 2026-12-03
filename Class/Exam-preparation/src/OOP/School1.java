package OOP;
import java.util.ArrayList;

class School1 {
    private String schoolName;
    private ArrayList<Person> people;


    public School1(String schoolName){
        this.schoolName = schoolName;
        people = new ArrayList<>();
    }
    public void addPerson(Person person){
        people.add(person);
    }

    public void displayAllPeople(){
        for (Person person : people ){
            person.displayInfo();
        }
    }

    public void conductTraining(){
        for (Person person : people){
            if (person instanceof Trainable1){
                Trainable1 trainable = (Trainable1) person;
                trainable.train();
                trainable.showTrainingInfo();
            }
        }
    }
}

