package Threads;

class BankAccount2{
    private double balance;
    private boolean valueSet = false;

    public synchronized void deposit(double amount){
        while(valueSet){
            try{
                wait();
            }
            catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }

        balance += amount;
        valueSet =true;
        notify();
    }

    public synchronized void displayBalance(){
        while(!valueSet){
            try{
                wait();
            }
            catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("The current balance is: " + balance);
        valueSet = false;
        notify();
    }
}

public class BankAccountDemo{
    public static void main(String[] args){
        BankAccount2 acc1 = new BankAccount2();

        Thread thread1 = new Thread(()->{
            for (int i = 0; i<10; i++){
                acc1.deposit(i*100);
            }
        });

        Thread thread2 = new Thread(()->{
            for (int i = 0; i<10; i++){
                acc1.displayBalance();
            }
        });

        thread1.start();
        thread2.start();

        try{
            thread1.join();
            thread2.join();
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.println(e.getMessage());
        }
    }
}