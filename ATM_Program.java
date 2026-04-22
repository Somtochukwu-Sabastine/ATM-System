public class ATM_Program {
    public static void main(String[] args) {
        // Create a Debit_Card object
        Debit_Card myCard = new Debit_Card("1234-5678-9012-3456", "2341", 1500.0);

        // Create a transaction object (any concrete subclass)
        ATM_Transaction transaction = new CashTransaction();

        // Pass both card and transaction to Secure_ATM
        Secure_ATM atm = new Secure_ATM(myCard, transaction);
        atm.accessATM();

        // Demonstrate Cash Transaction
        ATM_Transaction cashTx = new CashTransaction();
        cashTx.processTransaction(200.0);

        // Demonstrate Transfer Transaction
        ATM_Transaction transferTx = new TransferTransaction();
        transferTx.processTransaction(500.0);
    }
}