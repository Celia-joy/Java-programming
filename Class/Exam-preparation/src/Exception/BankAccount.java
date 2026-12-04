package Exception;

class BankAccount {
    private double balance;
    public BankAccount(double balance){
        this.balance = balance;
    }

    public double getBalance(){
        return balance;
    }

    public void withdraw(double amount){
        if (amount <= 0){
            throw new IllegalArgumentException("The amount must be greater than zero");
        }

        if(amount > balance){
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        balance = balance - amount;
        System.out.println("Withdrawal was successful");
    }


}