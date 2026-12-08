package Collections;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.HashMap;

class StudentMarks {
    public static void main (String[] args){

        HashSet<Integer> marks = new HashSet<>();
        marks.add(80);
        marks.add(90);
        marks.add(75);
        marks.add(80);
        marks.add(65);
        marks.add(90);

        System.out.println(marks);

        System.out.println(marks.size());
        System.out.println(marks.contains(75));
        marks.remove(65);

        System.out.println(marks);

        TreeSet<Integer> marks1 = new TreeSet<>();
        marks1.add(45);
        marks1.add(90);
        marks1.add(65);
        marks1.add(30);
        marks1.add(80);
        marks1.add(65);
        System.out.println(marks1.size());
        System.out.println(marks1);
        System.out.println(marks1.first());
        System.out.println(marks1.last());
        System.out.println(marks1.higher(65));
        marks1.remove(45);
        System.out.println(marks1);

        HashMap<Integer, String> students = new HashMap<>();
        students.put(101, "Celia" );
        students.put(102, "Joy" );
        students.put(103, "Jenny" );
        students.put(104, "Eunice" );

        System.out.println(students);
        System.out.println(students.get(102));
        System.out.println(students.containsKey(103));
        System.out.println(students.containsValue("Celia"));
        students.put(104, "Alice");
        students.remove(101);
        System.out.println(students);
        System.out.println(students.keySet());






    }
}