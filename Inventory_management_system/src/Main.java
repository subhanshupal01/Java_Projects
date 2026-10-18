import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory<Product> inventory = new Inventory<>();

        int choice;
        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Add Stock");
            System.out.println("7. Sell Stock");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

//          prevent invalid choice
            if (sc.hasNextInt()){
                choice = sc.nextInt();
            }
            else {
                System.out.println("Invalid input! please enter a number");
                sc.nextLine();
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Enter product ID: ");
                    int productID = sc.nextInt();

                    System.out.println("Enter Product Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.println("Enter Product Price: ");
                    double price = sc.nextDouble();

                    System.out.println("Enter Product Quantity: ");
                    int quantity = sc.nextInt();

                    Product product = new Product(productID, name, price, quantity);
                    inventory.addItem(product);
                    break;

                case 2:
                    inventory.displayItem();
                    break;

                case 3:
                    System.out.println("Enter Product ID: ");
                    inventory.searchItem(sc.nextInt());
                    break;

                case 4:
                    System.out.println("Enter Product ID: ");
                    int id = sc.nextInt();
                    System.out.println("Enter price: ");
                    double itemPrice = sc.nextInt();
                    System.out.println("Enter quantity: ");
                    int itemQuantity = sc.nextInt();

                    inventory.updateItem(id, itemPrice, itemQuantity);
                    break;

                case 5:
                    System.out.println("Enter Product ID: ");
                    inventory.delteItem(sc.nextInt());
                    break;

                case 6:
                    System.out.println("Enter Product ID: ");
                    int deleteID = sc.nextInt();
                    System.out.println("Enter quantity: ");
                    int deleteQuantity = sc.nextInt();
                    inventory.addStock(deleteID, deleteQuantity);
                    break;

                case 7:
                    System.out.println("Enter Product ID: ");
                    int sellProductID = sc.nextInt();
                    System.out.println("Enter quantity: ");
                    int sellProductQuantity = sc.nextInt();

                    inventory.sellStock(sellProductID, sellProductQuantity);
                    break;

                case 8:
                    System.out.println("Thanks for using our services!!");
                    break;

                default:
                    System.out.println("Invalid choice!! Enter number between 1 to 8 ");
            }
        } while (choice != 8);

        sc.close();
    }
}
