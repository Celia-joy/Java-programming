package Exception;

public class Main {
    public static void main(String[] args){
        BankAccount acc1 = new BankAccount(50000);

        try {
            acc1.withdraw(-60000);
            System.out.println("Remaining balance: " + acc1.getBalance());
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }

        finally{
            System.out.println("Program finished.");
        }
    }
}