import java.util.ArrayList;

public class Inventory<T extends Product> {
    private ArrayList<T> items = new ArrayList<>();

    //    add item
    public void addItem(T item) {
        if (item.getId() <= 0) {
            System.out.println("Product ID must be a positive ");
            return;
        }
        if (item.getPrice() < 0 || item.getQuantity() < 0) {
            System.out.println("Price and quantity cannot be negative!");
            return;
        }

//        check duplicate id
        for (T existingItem : items) {
            if (existingItem.getId() == item.getId()) {
                System.out.println("Item already exists");
                return;
            }
        }
        items.add(item);
        System.out.println("Item added successfully");
    }

    //    display all items
    public void displayItem() {
        if (items.isEmpty()) {
            System.out.println("There is no items in the inventory");
            return;
        }

        for (T item : items) {
            System.out.println("-------------------------------------");
            System.out.println(item);
            System.out.println("-------------------------------------");
        }
    }

    //    search item by id
    public void searchItem(int id) {
        for (T item : items) {
            if (item.getId() == id) {
                System.out.println("Item found successfully");
                System.out.println(item);
                return;
            }
        }
        System.out.println("Item not found");
    }

    //    update item
    public void updateItem(int id, double price, int quantity) {
        if (price < 0 || quantity < 0) {
            System.out.println("Price and quantity cannot be negative!");
            return;
        }
        for (T item : items) {
            if (item.getId() == id) {
                item.setPrice(price);
                item.setQuantity(quantity);
                System.out.println("Item updated successfully");
                return;
            }
        }
        System.out.println("Item not found");
    }

    //    delete item
    public void delteItem(int id) {
        for (T item : items) {
            if (item.getId() == id) {
                items.remove(item);
                System.out.println("Item deleted successfully");
                return;
            }
        }
        System.out.println("Item not found");
    }

    //    add stock
    public void addStock(int id, int quantity) {

        for (T item : items) {
            if (item.getId() == id) {
                if (quantity <= 0) {
                    System.out.println("Quantity must be greater than zero!");
                    return;
                }

                item.setQuantity(item.getQuantity() + quantity);
                System.out.println("stock added successfully");
                return;
            }
        }
        System.out.println("Item not found");
    }

    //    sell stock
    public void sellStock(int id, int quantity) {
        for (T item : items) {
            if (item.getId() == id) {
                if (quantity <= 0) {
                    System.out.println("Quantity must be greater than zero!");
                    return;
                }

                if (quantity > item.getQuantity()) {
                    System.out.println("Insufficient stock! ");
                    return;
                }

                item.setQuantity(item.getQuantity() - quantity);
                System.out.println("Item sold successfully");
                return;
            }
            System.out.println("item not found");
        }
    }
}

