import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
          products.add(product);
          System.out.println("Product added Successfully!");
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("No products Available!");
        }

        for (Product product : products) {
            System.out.println("__________________");
            System.out.println(product);
        }
    }

    public Product searchProduct(int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                return product;
            }
        }
        return null;
    }

    public Boolean updateProduct(int id, int quantity) {
        Product product = searchProduct(id);
        if (product == null || quantity < 0) {
            return false;
        }
        product.setQuantity((quantity));
        return true;
    }

    public Boolean deleteProduct(int id){
        Product product = searchProduct(id);

        if(product == null) {
            return false;
        }

        products.remove(product);
        return true;
    }
 }
