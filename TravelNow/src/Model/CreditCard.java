package Model;

public class CreditCard extends PaymentMethod {
    private String cardNumber;
    private String cardHolder;
    private String expirationDate;

    public CreditCard(String paymentId, double amount, String cardNumber, String cardHolder, String expirationDate) {
        super(paymentId, amount);
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.expirationDate = expirationDate;
    }
    
    public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public String getCardHolder() {
		return cardHolder;
	}

	public void setCardHolder(String cardHolder) {
		this.cardHolder = cardHolder;
	}

	public String getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(String expirationDate) {
		this.expirationDate = expirationDate;
	}

	@Override
    public void processPayment() {
        System.out.println("Procesando pago con tarjeta de credito: " + cardNumber);
    }
}