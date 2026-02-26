package TongHopOop;

public class ProductManager {
	private static ProductManager instance;
	private Product[] products = new Product[100];
	private int count = 0;

	private ProductManager() {
	}

	public static ProductManager getInstance() {
		if (instance == null) {
			instance = new ProductManager();
		}
		return instance;
	}

	public void addProduct(Product product) {
		if (product != null && count < products.length) {
			products[count] = product;
			count++;
		}
	}

	public void showAll() {
		if (count == 0) {
			System.out.println("Danh sách trống");
			return;
		}

		for (int i = 0; i < count; i++) {
			products[i].showInfo();
		}
	}

	public double totalInventoryValue() {
		double sum = 0;
		for (int i = 0; i < count; i++) {
			sum += products[i].getFinalPrice() * products[i].getQuantity();
		}

		return sum;
	}

}
