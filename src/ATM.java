class ATM
{
    private int pin=1234;
    private double balance=5000;

    public void verifyPin(int enteredPin)
            throws InvalidPinException
    {
        if(enteredPin!=pin)
        {
            throw new InvalidPinException("Invalid PIN");
        }
    }

    public void deposit(double amount)
            throws NegativeAmountException
    {
        if(amount<=0)
        {
            throw new NegativeAmountException("Amount must be positive");
        }

        balance+=amount;

        System.out.println("Deposit Successful");
    }

    public void withdraw(double amount)
            throws NegativeAmountException,
            InsufficientBalanceException
    {
        if(amount<=0)
        {
            throw new NegativeAmountException("Amount must be positive");
        }

        if(amount>balance)
        {
            throw new InsufficientBalanceException("Insufficient Balance");
        }

        balance-=amount;

        System.out.println("Withdrawal Successful");
    }

    public void checkBalance()
    {
        System.out.println("Balance : ₹"+balance);
    }
}
