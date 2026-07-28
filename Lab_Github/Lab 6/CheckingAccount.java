public class CheckingAccount extends BankAccount {
    private static final double FEE = 0.15;
    private static final String ACCOUNT_SUFFIX = "-10";

    //   Standard constructor for a new checking account.
     
    public CheckingAccount(final String name, final double initialAmount) {
        super(name, initialAmount);        
        final String formattedAccountNumber = super.getAccountNumber() + ACCOUNT_SUFFIX;
        super.setAccountNumber(formattedAccountNumber);
    }

    // Withdraws money from the account while automatically applying a processing fee.
     
    @Override
    public boolean withdraw(final double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        
        final double totalAmount = amount + FEE;
        return super.withdraw(totalAmount);
    }
}
