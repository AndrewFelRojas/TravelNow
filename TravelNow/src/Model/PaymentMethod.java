package Model;
public abstract class PaymentMethod {
    protected String paymentId;
    protected double amount;

    public PaymentMethod(String paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
    }

    public abstract void processPayment();

    // Getters and setters
    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}