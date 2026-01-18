import java.io.*;
import java.util.*;

class Product implements Serializable {
    private long id;
    private String name;
    private String brand;
    private double price;
    private String description;
    private int numberInStock;

    public Product() {}

    public Product(long id, String name, String brand, double price, String description, int numberInStock) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.description = description;
        this.numberInStock = numberInStock;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public int getNumberInStock() { return numberInStock; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Brand: " + brand + ", Price: " + price +
                ", Stock: " + numberInStock;
    }
}

interface IProductMetier {
    void add();
    List<Product> getAll();
    Product findById(long id);
    void delete(long id);
    void saveAll();
}

class ProductMetierImpl implements IProductMetier {
    private List<Product> products;
    private String fileName;
    private Scanner scanner;

    public ProductMetierImpl(String fileName) {
        this.fileName = fileName;
        this.products = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        loadAll();
    }

    @Override
    public void add() {
        System.out.print("Enter product ID: ");
        long id = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        System.out.print("Enter brand: ");
        String brand = scanner.nextLine();

        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.print("Enter number in stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();

        products.add(new Product(id, name, brand, price, description, stock));
        System.out.println("Product added successfully.");
    }

    @Override
    public List<Product> getAll() {
        return new ArrayList<>(products);
    }

    @Override
    public Product findById(long id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    @Override
    public void delete(long id) {
        products.removeIf(p -> p.getId() == id);
        System.out.println("Product deleted.");
    }

    @Override
    public void saveAll() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(products);
            System.out.println("Products saved to " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving products: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadAll() {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            products = (List<Product>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading products: " + e.getMessage());
        }
    }
}

public class ex2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductMetierImpl metier = new ProductMetierImpl("products.dat");
        int choice;

        do {
            System.out.println("\n=== Product Management Menu ===");
            System.out.println("1. Display all products");
            System.out.println("2. Search product by ID");
            System.out.println("3. Add new product");
            System.out.println("4. Delete product by ID");
            System.out.println("5. Save products");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    List<Product> products = metier.getAll();
                    if (products.isEmpty()) {
                        System.out.println("No products available.");
                    } else {
                        for (Product p : products) {
                            System.out.println(p);
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter product ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    Product p = metier.findById(id);
                    if (p != null) {
                        System.out.println(p);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;
                case 3:
                    metier.add();
                    break;
                case 4:
                    System.out.print("Enter product ID to delete: ");
                    long delId = scanner.nextLong();
                    scanner.nextLine();
                    metier.delete(delId);
                    break;
                case 5:
                    metier.saveAll();
                    break;
                case 6:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        scanner.close();
    }
}