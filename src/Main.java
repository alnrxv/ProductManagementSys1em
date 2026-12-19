public class Main {

    public static void main(String[] args) {

        // Create an array of 5 products
        Product[] products = new Product[5];

        // Product 1 - Default constructor + setters
        products[0] = new Product();
        products[0].setName("Laptop");
        products[0].setCategory("Electronics");
        products[0].setPrice(450000);

        // Product 2 - Parameterized constructor
        products[1] = new Product("Chair", "Furniture", 35000);

        // Product 3 - Default constructor + setters
        products[2] = new Product();
        products[2].setName("Notebook");
        products[2].setCategory("Stationery");
        products[2].setPrice(1500);

        // Product 4 - Parameterized constructor
        products[3] = new Product("Monitor", "Electronics", 95000);

        // Product 5 - Parameterized constructor
        products[4] = new Product("Backpack", "Accessories", 18000);

        // Display all products
        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}