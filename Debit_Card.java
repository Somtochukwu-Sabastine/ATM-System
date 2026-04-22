public class Debit_Card extends ATM_Card {
    public Debit_Card(String cardNumber, String cardPin, double balance) {
        super(cardNumber, cardPin, balance);
    }

    @Override
    public double withdrawLimit() { return 1000.00; }

    @Override
    public String cardType() { return "Debit Card - Think Smart Card"; }
}
