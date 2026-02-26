package TongHopOop;

public class ProductBuilder {
	String id;
	String name;
	String brand;
	String origin;
	double price;
	double weight;
	int quantity;
	int warrantyMonths;
	int power;
	int expiryYear;

	public ProductBuilder setId(String id) {
		this.id = id;
		return this;
	}

	public ProductBuilder setName(String name) {
		this.name = name;
		return this;
	}

	public ProductBuilder setPrice(double price) {
		this.price = price;
		return this;
	}

	public ProductBuilder setBrand(String brand) {
		this.brand = brand;
		return this;
	}

	public ProductBuilder setOrigin(String origin) {
		this.origin = origin;
		return this;
	}

	public ProductBuilder setQuantity(int quantity) {
		this.quantity = quantity;
		return this;
	}

	public ProductBuilder setWarrantyMonths(int warrantyMonths) {
		this.warrantyMonths = warrantyMonths;
		return this;
	}

	public ProductBuilder setPower(int power) {
		this.power = power;
		return this;
	}

	public ProductBuilder setExpiryYear(int expiryYear) {
		this.expiryYear = expiryYear;
		return this;
	}

	public ProductBuilder setWeight(double weight) {
		this.weight = weight;
		return this;
	}

	public Product buildElectronic() {
		return new ElectronicProduct(id, name, price, brand, origin, quantity, warrantyMonths, power);
	}

	public Product buildFood() {
		return new FoodProduct(id, name, price, brand, origin, quantity, expiryYear, weight);
	}

}
