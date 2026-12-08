package ThreadSafeBankAccount;

class BankAccount {
    private double balance;

    public BankAccount(double balance){
        this.balance = balance;
    }

    public synchronized void deposit(double amount){
        if (amount > 0){
            balance = balance + amount;
        }
    }

    public synchronized void withdraw(double amount){
        if (amount > 0 && balance >= amount ){
            balance = balance - amount;
        }
    }

    public synchronized double getBalance(){
        return balance;
    }

}