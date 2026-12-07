
import java.util.ArrayList;

class MenuItem {
    private String itemName;
    private double price;

    MenuItem(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
    }

    String getItemName() {
        return itemName;
    }

    double getPrice() {
        return price;
    }
}

class Customer {
    private String customerName;

    Customer(String customerName) {
        this.customerName = customerName;
    }

    String getCustomerName() {
        return customerName;
    }
}

class Order {
    private Customer customer;
    private ArrayList<MenuItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    void addItem(MenuItem item) {
        items.add(item);
    }

    void displayBill() {
        double total = 0;

        System.out.println("Customer: " +
                           customer.getCustomerName());

        for (MenuItem item : items) {
            System.out.println(item.getItemName() +
                               " - Rs. " + item.getPrice());

            total += item.getPrice();
        }

        double discount = 0;

        if (total >= 1000) {
            discount = total * 0.10;
        }

        double finalBill = total - discount;

        System.out.println("Total: Rs. " + total);
        System.out.println("Discount: Rs. " + discount);
        System.out.println("Final Bill: Rs. " + finalBill);
    }
}

class Restaurant {
    ArrayList<MenuItem> menu = new ArrayList<>();

    void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    void displayMenu() {
        for (MenuItem item : menu) {
            System.out.println(item.getItemName() +
                               " - Rs. " + item.getPrice());
        }
    }
}

public class Main8 {
    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant();

        MenuItem m1 = new MenuItem("Pizza", 500);
        MenuItem m2 = new MenuItem("Burger", 250);
        MenuItem m3 = new MenuItem("Pasta", 400);

        restaurant.addMenuItem(m1);
        restaurant.addMenuItem(m2);
        restaurant.addMenuItem(m3);

        Customer c1 = new Customer("Rahul");

        Order order = new Order(c1);

        order.addItem(m1);
        order.addItem(m2);
        order.addItem(m3);

        System.out.println("Restaurant Menu:");
        restaurant.displayMenu();

        System.out.println("\nOrder Bill:");
        order.displayBill();
    }
}
