package ThreadSafeBankAccount;
import java.lang.InterruptedException;

class WithdrawTask implements Runnable{
    private BankAccount account;

    public WithdrawTask(BankAccount account){
        this.account = account;
    }

    @Override
    public void run(){
        System.out.println("Withdrawal Running");

        try {
            for (int i =0 ; i < 3; i++){
                account.withdraw(50);
                Thread.sleep(200);
                System.out.println(Thread.currentThread().getName()+  " withdrew 50");
            }
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}