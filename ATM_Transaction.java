// Base transaction class
class ATM_Transaction {
    public void deposit(double amount, ATM_Card card) {
        card.balance += amount;
        System.out.println("Deposited $" + amount + ". New Balance: $" + card.balance);
    }

    public void withdraw(double amount, ATM_Card card) {
        if (amount <= card.withdrawLimit() && amount <= card.balance) {
            card.balance -= amount;
            System.out.println("Withdrew $" + amount + ". New Balance: $" + card.balance);
        } else {
            System.out.println("Withdrawal denied. Limit or balance exceeded.");
        }
    }

    // Method to be overridden by subclasses
    public void processTransaction(double amount) {
        System.out.println("Generic transaction processing.");
    }
}

// Cash transaction (just prints a message)
class CashTransaction extends ATM_Transaction {
    @Override
    public void processTransaction(double amount) {
        System.out.println("Processing cash transaction of $" + amount);
    }
}

// Transfer transaction (just prints a message)
class TransferTransaction extends ATM_Transaction {
    @Override
    public void processTransaction(double amount) {
        System.out.println("Processing transfer transaction of $" + amount);
    }
}