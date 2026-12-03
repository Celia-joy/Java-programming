package OOP;

class Person {
    private String name;
    private int age;
    public Person(String name, int age){
         this.name = name;
         this.age = age;
    }
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setAge(int age) {
         if (age < 1 || age > 120){
             System.out.println("Invalid age");
             return;
         }
         this.age = age;
    }

    public void displayInfo(){
         System.out.println("Name: " + name + "and Age: " + age);
    }
}