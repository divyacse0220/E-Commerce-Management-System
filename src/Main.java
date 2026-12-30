public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductService();

        Product p1 =  new Product(101, "Laptop", "Electronics", 50000, 1);
        Product p2 = new Product(102, "Mobile", "Electronics", 35000, 15);
        Product p3 = new Product(103, "HeadPhone", "Electronics", 1500, 11);

        productService.addProduct(p1);
        productService.addProduct(p2);
        productService.addProduct(p3);

        System.out.println("/nAll Products: ");
        productService.displayProducts();

        System.out.println("/nSearching Products: ");
        Product result = productService.searchProduct(102);

        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("Product Not found");
        }

        productService.updateProduct(105, 25);
        productService.deleteProduct(103);

        System.out.println("/nUpdated Products list:");
        productService.displayProducts();

    }
}