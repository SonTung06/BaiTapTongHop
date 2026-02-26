package TongHopOop;

public class FoodProduct extends Product {
	private int expiryYear;
	private double weight;

	public FoodProduct(String id, String name, double price, String brand, String origin, int quantity, int expiryYear,
			double weight) {
		super(id, name, price, brand, origin, quantity);
		this.expiryYear = expiryYear;
		this.weight = weight;
	}

	@Override
	public double getFinalPrice() {
		return price;
	}

	@Override
	public void showInfo() {
		super.showInfo();
		System.out.println("Expiry Year: " + expiryYear);
		System.out.println("Weight: " + weight);
	}
}
