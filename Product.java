package TongHopOop;

public abstract class Product implements Cloneable {
	protected String id;
	protected String name;
	protected double price;
	protected String brand;
	protected String origin;
	protected int quantity;

	public Product(String id, String name, double price, String brand, String origin, int quantity) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.brand = brand;
		this.origin = origin;
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}

	public abstract double getFinalPrice();

	public void showInfo() {
		System.out.println("ID: " + id);
		System.out.println("Name: " + name);
		System.out.println("Brand: " + brand);
		System.out.println("Origin: " + origin);
		System.out.println("Price: " + price);
		System.out.println("Quantity: " + quantity);
		System.out.println("Final Price: " + getFinalPrice());
	}

	@Override
	public Product clone() {
		try {
			return (Product) super.clone();
		} catch (CloneNotSupportedException e) {
			return null;
		}
	}
}
