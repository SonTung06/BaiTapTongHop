package TongHopOop;

public class ProductFactory {
	public Product createProduct(String type, ProductBuilder builder) {
		if (type.equalsIgnoreCase("ELECTRONIC")) {
			return builder.buildElectronic();
		}

		if (type.equalsIgnoreCase("FOOD")) {
			return builder.buildFood();
		}
		return null;
	}

}
