package GenericsPractice;

class Storage <T>{
    private T item;

    public Storage(T item){
        this.item = item;
    }

    public void setItem(T item){
        this.item = item;
    }

    public T getItem(){
        return item;
    }

    public static <T> void displayItem(T item){
        System.out.println(item);
    }

    public static <T> void displayArray(T[] items){
        for (int i = 0; i < items.length; i++){
            System.out.println(items[i]);
        }
    }
};

class NumberStorage<T extends Number>{

    private T value;

    public NumberStorage(T value){
        this.value = value;
    }

    public double getDoubleValue(){
        return value.doubleValue();
    }

}