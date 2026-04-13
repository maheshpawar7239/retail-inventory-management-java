import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Retail Inventory Management System =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Stock");
            System.out.println("4. Delete Product");
            System.out.println("5. Record Sale");
            System.out.println("6. View Sales Report");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Product Name: "); String name = sc.nextLine();
                    System.out.print("Category: "); String cat = sc.nextLine();
                    System.out.print("Price: "); double price = sc.nextDouble();
                    System.out.print("Quantity: "); int qty = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Supplier: "); String sup = sc.nextLine();
                    manager.addProduct(name, cat, price, qty, sup);
                    break;
                case 2:
                    manager.viewAllProducts();
                    break;
                case 3:
                    System.out.print("Product ID: "); int pid = sc.nextInt();
                    System.out.print("New Quantity: "); int newQty = sc.nextInt();
                    manager.updateStock(pid, newQty);
                    break;
                case 4:
                    System.out.print("Product ID to delete: "); int did = sc.nextInt();
                    manager.deleteProduct(did);
                    break;
                case 5:
                    System.out.print("Product ID: "); int sid = sc.nextInt();
                    System.out.print("Quantity to sell: "); int sqty = sc.nextInt();
                    manager.recordSale(sid, sqty);
                    break;
                case 6:
                    manager.viewSalesReport();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}