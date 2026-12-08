package ThreadSafeBankAccount;

class DepositTask implements Runnable {
    private BankAccount account;

    public DepositTask(BankAccount account){
        this.account = account;
    }

    @Override
    public void run(){
        System.out.println("Deposit running");

        try {
            for (int i =0 ; i < 5; i++){
                account.deposit(100);
                Thread.sleep(200);
                System.out.println(Thread.currentThread().getName() +  " deposited 100");
            }

        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}