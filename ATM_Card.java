public class ATM_Card {
    protected String cardNumber;
    protected String cardPin;
    protected double balance;

    public ATM_Card(String cardNumber, String cardPin, double balance) {
        this.cardNumber = cardNumber;
        this.cardPin = cardPin;
        this.balance = balance;
    }

    public double withdrawLimit() { return 500.00; }
    public String cardType() { return "Think Smart Card"; }

    public boolean verifyPin(String enteredPin) {
        return this.cardPin.equals(enteredPin);
    }

    public void displayBalance() {
        System.out.println("Your Current Balance is: $" + balance);
    }
}
