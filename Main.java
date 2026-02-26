package TongHopOop;
import java.util.*;
public class Main {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		
		int choice;

		do {
			System.out.println("===== MENU =====");
			System.out.println("1. Thêm sản phẩm điện tử");
			System.out.println("2. Thêm sản phẩm thực phẩm");
			System.out.println("3. Hiển thị danh sách sản phẩm");
			System.out.println("4. Tính tổng giá trị tồn kho");
			System.out.println("0. Thoát");
			System.out.print("Chọn: ");
			choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1: {
				addElectronicProduct();
				break;
			}

			case 2: {
				addFoodProduct();
				break;
			}

			case 3: {
				ProductManager.getInstance().showAll();
				break;
			}

			case 4: {
				System.out.println("Tổng giá trị tồn kho: " + ProductManager.getInstance().totalInventoryValue());
				break;
			}

			case 0: {
				System.out.println("Thoát");
				break;
			}

			default: {
				System.out.println("Lựa chọn không hợp lệ");
			}
		}

		} while (choice != 0);
	}

	static void addElectronicProduct() {
		ProductManager manager = ProductManager.getInstance();
		ProductFactory factory = new ProductFactory();

		System.out.print("ID: ");
		String id = sc.nextLine();

		System.out.print("Name: ");
		String name = sc.nextLine();

		System.out.print("Price: ");
		double price = sc.nextDouble();
		sc.nextLine();

		System.out.print("Quantity: ");
		int quantity = Integer.parseInt(sc.nextLine());

		if (price < 0 || quantity < 0) {
			System.out.println("Dữ liệu ko đúng");
			return;
		}

		System.out.print("Brand: ");
		String brand = sc.nextLine();

		System.out.print("Origin: ");
		String origin = sc.nextLine();

		System.out.print("Warranty Months: ");
		int warranty = Integer.parseInt(sc.nextLine());


		System.out.print("Power: ");
		int power = Integer.parseInt(sc.nextLine());

		if (warranty < 0) {
			System.out.println("Dữ liệu không đúng");
			return;
		}
		ProductBuilder builder = new ProductBuilder()
				.setId(id)
				.setName(name)
				.setPrice(price)
				.setQuantity(quantity)
				.setBrand(brand)
				.setOrigin(origin)
				.setWarrantyMonths(warranty)
				.setPower(power);

		manager.addProduct(factory.createProduct("ELECTRONIC", builder));
	}
	static void addFoodProduct() {
        ProductManager manager = ProductManager.getInstance();
        ProductFactory factory = new ProductFactory();

        System.out.print("ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Quantity: ");
        int quantity = Integer.parseInt(sc.nextLine());
        

        if (price < 0 || quantity < 0)
        {
            System.out.println("Dữ liệu không đúng");
            return;
        }

        System.out.print("Brand: ");
        String brand = sc.nextLine();

        System.out.print("Origin: ");
        String origin = sc.nextLine();

        System.out.print("Expiry Year: ");
        int expiryYear = Integer.parseInt(sc.nextLine());

        System.out.print("Weight: ");
        double weight = Double.parseDouble( sc.nextLine());

        if (expiryYear < 2026)
        {
            System.out.println("Dữ liệu không đúng");
            return;
        }

        ProductBuilder builder = new ProductBuilder()
                .setId(id)
                .setName(name)
                .setPrice(price)
                .setQuantity(quantity)
                .setBrand(brand)
                .setOrigin(origin)
                .setExpiryYear(expiryYear)
                .setWeight(weight);

        manager.addProduct(factory.createProduct("FOOD", builder));
    }
}
