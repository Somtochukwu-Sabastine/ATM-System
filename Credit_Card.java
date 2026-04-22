public class Credit_Card extends ATM_Card{
    public Credit_Card(String var1, String var2, double var3) {
        super(var1, var2, var3);
    }

    public double withdrawLimit() {
        return (double)5000.0F;
    }

    public String cardType() {
        return "Premium Credit Card";
    }
}
