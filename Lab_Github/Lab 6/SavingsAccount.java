public class SavingsAccount extends BankAccount {
    // Define the interest rate as a constant
    private static final double DEFAULT_RATE = 0.025;
    
    private final int savingsNumber;

    //constructor for a new savings account.
     
    public SavingsAccount(String name, double initialBalance) {
        super(name, initialBalance);
        this.savingsNumber = 0;
        // Directly updates the account number format in the parent class
        super.setAccountNumber(super.getAccountNumber() + "-" + this.savingsNumber);
    }

    //Copy constructor to create a new sub-account with a specific balance.
   
    public SavingsAccount(SavingsAccount original, double balance) {
        super(original, balance);
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.savingsNumber = original.savingsNumber + 1;
        super.setAccountNumber(super.getAccountNumber() + "-" + this.savingsNumber);
    }

    // Calculates monthly interest and deposits it into the account.
     
    public void postInterest() {
        double monthlyInterest = getBalance() * (DEFAULT_RATE / 12);
        deposit(monthlyInterest);
    }
}
