public class Product {
    int id;
    String name;
    double price;
    int quantity;
    public Product(int id,String name, double price, int quantity){
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    //      method to display product
    public void displayProduct(){

        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
        System.out.println("Product Quantity: " + quantity);
    }

//    get ID
    public int getId() {
        return id;
    }

//    Get Price
    public double getPrice() {
        return price;
    }

//    Set price
    public void setPrice(double price) {
        this.price = price;
    }

//    Get quantity
    public int  getQuantity(){
        return quantity;
    }

//    Set Quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    //    add toString method
    @Override
    public String toString(){
        return "Product ID: " + id +
                " \nName: " + name +
                " \nPrice: " + price +
                " \nQuantity: " + quantity;
    }

}
