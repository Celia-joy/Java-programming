package StudentFileManager;
import java.io.*;

public class Main {
    public static void main(String[] args){
        Student s1 = new Student(101, "Celia", 99.9);
        Student s2 = new Student(102, "Joy", 99.8);
        Student s3 = new Student(103, "Jenny", 100);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("student.txt"))){
            writer.write(s1.getId() + "," + s1.getName() + "," + s1.getMarks());
            writer.newLine();

            writer.write(s2.getId() + "," + s2.getName() + "," + s2.getMarks());
            writer.newLine();

            writer.write(s3.getId() + "," + s3.getName() + "," + s3.getMarks());
            writer.newLine();

        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }

        try(BufferedReader reader = new BufferedReader(new FileReader("student.txt"))){
             String line;

             while((line = reader.readLine()) != null){
                 System.out.println(line);
             }

        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }

        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("student.dat"))){
            output.writeObject(s1);
            output.writeObject(s2);
            output.writeObject(s3);

        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("student.dat"))){

            /*
            Student st1 = (Student) input.readObject();
            Student st2 = (Student) input.readObject();
            Student st3 = (Student) input.readObject();

            System.out.println(st1.getId() + ", " + st1.getName() + " , " + st1.getMarks());
            System.out.println(st2.getId() + ", " + st2.getName() + " , " + st2.getMarks());
            System.out.println(st3.getId() + ", " + st3.getName() + " , " + st3.getMarks());

             */

            while (true){
                Student st = (Student) input.readObject();
                System.out.println(st.getId() + ", " + st.getName() + " , " + st.getMarks());

            }
        }
        catch (EOFException e) {
            System.out.println("Finished reading all students.");
        }

        catch(IOException | ClassNotFoundException e){
            System.out.println(e.getMessage());
        }


    }

}