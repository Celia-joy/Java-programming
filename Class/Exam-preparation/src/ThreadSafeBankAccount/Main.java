package ThreadSafeBankAccount;
import java.lang.InterruptedException;

public class Main {
    public static void main (String[] args){

        BankAccount account = new BankAccount(1000);
        DepositTask dt = new DepositTask(account);
        WithdrawTask wt = new WithdrawTask(account);

        Thread t1 = new Thread(dt, "Depositor");
        Thread t2 = new Thread(wt, "Withdrawer");

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
            System.out.println("Final balance: " + account.getBalance());
        }
        catch(InterruptedException e ){
            Thread.currentThread().interrupt();
        }
    }
}