public class BankAccountChecker {

    public void checkBalance(int balance) throws InvalidBalanceException {
        if (balance < 500) {
            throw new InvalidBalanceException("Balance is less than ₹500. Minimum balance required is ₹500.");
        }
    }

    public static void main(String[] args) throws InvalidBalanceException { 
        BankAccountChecker checker = new BankAccountChecker();

        int balance1 = 1200;
        int balance2 = 450; 
        int balance3 = 500;

        System.out.println("--- Bank Balance Checks ---");

        System.out.println("Checking balance: ₹" + balance1);
        checker.checkBalance(balance1);
        System.out.println("Balance is sufficient.");

        System.out.println(); 

        System.out.println("Checking balance: ₹" + balance2);
        checker.checkBalance(balance2);
        System.out.println("Balance is sufficient."); 

        System.out.println(); 

        System.out.println("Checking balance: ₹" + balance3);
        checker.checkBalance(balance3);
        System.out.println("Balance is sufficient.");
    }
}

class InvalidBalanceException extends Exception {
    public InvalidBalanceException(String message) {
        super(message);
    }
}
