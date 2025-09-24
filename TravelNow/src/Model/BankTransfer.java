package Model;

public class BankTransfer extends PaymentMethod {
    private String bankName;
    private String accountNumber;

    public BankTransfer(String paymentId, double amount, String bankName, String accountNumber) {
        super(paymentId, amount);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing bank transfer from: " + bankName);
    }

    // Getters and setters
    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
}