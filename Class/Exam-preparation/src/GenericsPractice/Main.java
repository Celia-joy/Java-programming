package GenericsPractice;

public class Main{
    public static void main(String[] args){
        Storage<String> name = new Storage<>("Celia");
        Storage<Integer> age = new Storage<>(16);

        name.displayItem("Celia");
        age.displayItem(16);

        NumberStorage<Integer> n1 = new NumberStorage<>(25);
        NumberStorage<Double> n2 = new NumberStorage<>(15.5);

        System.out.println(n1.getDoubleValue());
        System.out.println(n2.getDoubleValue());
    }
}