import java.util.HashMap;
import java.util.Map;

class Product {
    String name;
    int quantity;

    Product(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    void display() {
        System.out.println(name + " : " + quantity);
    }
}

class Inventory {
    HashMap<String, Product> stock = new HashMap<>();

    void addProduct(String id, String name, int quantity) {
        stock.put(id, new Product(name, quantity));
        System.out.println("Product added!");
    }

    void updateProduct(String id, int quantity) {
        if (stock.containsKey(id)) {
            stock.get(id).quantity = quantity;
            System.out.println("Product updated!");
        } else {
            System.out.println("Product not found!");
        }
    }

    void removeProduct(String id) {
        stock.remove(id);
        System.out.println("Product removed!");
    }

    void displayInventory() {
        System.out.println("\nInventory:");
        for (Map.Entry<String, Product> item : stock.entrySet()) {
            System.out.print(item.getKey() + " -> ");
            item.getValue().display();
        }
    }
}

public class InventorySystem {
    public static void main(String[] args) {
        Inventory inv = new Inventory();

        inv.addProduct("P1", "Pen", 20);
        inv.addProduct("P2", "Book", 10);

        inv.displayInventory();

        inv.updateProduct("P1", 15);
        inv.removeProduct("P2");

        inv.displayInventory();
    }
}