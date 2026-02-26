package TongHopOop;

public class ElectronicProduct extends Product {
	private int warrantyMonths;
	private int power;

	public ElectronicProduct(String id, String name, double price, String brand, String origin, int quantity,
			int warrantyMonths, int power) {
		super(id, name, price, brand, origin, quantity);
		this.warrantyMonths = warrantyMonths;
		this.power = power;
	}

	@Override
	public double getFinalPrice() {
		return price * 1.1;
	}

	@Override
	public void showInfo() {
		super.showInfo();
		System.out.println("Warranty Months: " + warrantyMonths);
		System.out.println("Power: " + power);
	}
}
