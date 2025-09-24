package Model;
public class TravelPackage {
    private String packageId;
    private String destination;
    private double basePrice;
    private int availableQuantity;

    public TravelPackage(String packageId, String destination, double basePrice, int availableQuantity) {
        this.packageId = packageId;
        this.destination = destination;
        this.basePrice = basePrice;
        this.availableQuantity = availableQuantity;
    }
    
    public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public double getBasePrice() {
		return basePrice;
	}

	public void setBasePrice(double basePrice) {
		this.basePrice = basePrice;
	}

	public int getAvailableQuantity() {
		return availableQuantity;
	}

	public void setAvailableQuantity(int availableQuantity) {
		this.availableQuantity = availableQuantity;
	}

	public boolean reduceAvailability() {
        if (availableQuantity > 0) {
            availableQuantity--;
            return true;
        }
        return false;
    }

    public void showPackage() {
        System.out.println(packageId + " - " + destination + " ($" + basePrice + ") Available: " + availableQuantity);
    }
}