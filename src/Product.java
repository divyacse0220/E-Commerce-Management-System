

public class Product {

    private int productId;
    private String productName;
    private String category;
    private double price;
    private int quantity;

    public Product(int productId, String productName, String category, double price, int quantity) {
        this.productId =  productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public void setQuantity(int quantity) {
        this.quantity =  quantity;
    }

    public String toString() {
        return "Product ID : " + productId + "/nProduct Name : "  + productName + "/nCategory : " + category + "/nPrice : " + price + "/nQuantity : " + quantity;
    }
}

