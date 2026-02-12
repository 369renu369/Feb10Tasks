import java.util.*;
import java.util.stream.*;

class Product { 
    private int id;
    private String name;
    private int stock;

    public Product(int id, String name, int stock) {
        this.id = id;
        this.name = name;
        setStock(stock);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getStock() { return stock; }

    public void setStock(int stock) {
        if (stock < 0) {
            System.out.println("Stock cannot be negative!");
        } else {
            this.stock = stock;
        }
    }

    public String toString() {
        return id + " - " + name + " | Stock: " + stock;
    }
}

public class Task9 {

    private static Map<Integer, Product> products = new HashMap<>();

    public static void addProduct(Product p) {
        products.put(p.getId(), p);
    }

    public static void updateProduct(int id, int newStock) {
        if (products.containsKey(id)) {
            products.get(id).setStock(newStock);
        }
    }

    public static void deleteProduct(int id) {
        products.remove(id);
    }

    public static Product searchProduct(int id) {
        return products.get(id);
    }

    public static List<Product> searchProduct(String name) {
        return products.values().stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    public static void stockReport() {
        System.out.println("\n--- Stock Report ---");
        products.values().stream()
                .forEach(System.out::println);
    }

    public static void main(String[] args) {

        addProduct(new Product(1, "Laptop", 10));
        addProduct(new Product(2, "Mouse", 20));
        addProduct(new Product(3, "Keyboard", 15));

        updateProduct(2, 25);     
        updateProduct(3, -5);     
        deleteProduct(1);         

        stockReport();

        System.out.println("\nSearch by ID (2): " + searchProduct(2));
        System.out.println("Search by Name (Mouse): " + searchProduct("Mouse"));
    }
}
