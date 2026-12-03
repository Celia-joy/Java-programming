package Threads;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.Scanner;

/*
//class Hello extends Thread{
class Hello implements Runnable {


    public void run(){
        for (int i=0; i<10; i++){
            System.out.println("Hello");
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }

        }
    }
}
*/

/*
//class Bye extends Thread{
class Bye implements Runnable {

    public void run(){
        for (int i=0; i<10; i++){
            System.out.println("Bye");
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }

        }
    }
}
*/

class Counter {
    AtomicInteger count = new AtomicInteger();

    public void increment(){
        count.incrementAndGet();
    }

    public void display(){
        System.out.println(count.get());
    }
}

class BankAccount {
    AtomicInteger balance = new AtomicInteger(0);
    public void deposit(int amount){
        balance.addAndGet(amount);
    }

    public void displayBalance(){
        System.out.println("Current balance: " + balance.get());
    }

}

public class Year2BThread {
    public static void main (String[] args) throws InterruptedException {
        //Hello t1 = new Hello();
        //Bye t2 = new Bye();

        //Threads.Counter c = new Threads.Counter();
        /*
        Thread t1 = new Thread(()-> {
            for (int i = 0; i < 100000; i++) {
                c.increment();
                System.out.println("t1: " + c.count);
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        );
        */
         /*

        Thread t2 = new Thread(()-> {
            for (int i = 0; i < 100000; i++) {
                c.increment();
                System.out.println("t2 :" + c.count);
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        );
        t1.start();
        t2.start();
        c.display();
         */

        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount();

        Thread inputThread = new Thread(() -> {
            System.out.println("Enter deposit money: ");
            int amount = scanner.nextInt();

            account.deposit(amount);
            System.out.println("Money deposited successfully!");
        });

        Thread displayThread = new Thread(() -> {
            account.displayBalance();
        });

        inputThread.start();
        inputThread.join();
        displayThread.start();
        displayThread.join();
        scanner.close();
    }
}