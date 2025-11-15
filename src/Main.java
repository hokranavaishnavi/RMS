import Model.Customer;
import Model.MenuItem;
import Model.Order;
import Services.CustomerService;
import Services.MenuServices;
import Services.OrderService;
import exception.AllException;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static MenuServices menuService = new MenuServices();
    static CustomerService customerService = new CustomerService();
    static OrderService orderService = new OrderService();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        boolean exit = false;
        while (!exit) {
            showMainMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            try {
                switch (choice) {
                    case 1 -> menuManagement();
                    case 2 -> customerManagement();
                    case 3 -> orderManagement();
                    case 4 -> {
                        System.out.println("Exiting application.");
                        exit = true;
                    }
                    default -> throw new AllException.MenuSelectionException("Invalid main menu choice: " + choice);
                }
            } catch (AllException.MenuSelectionException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\n--- Restaurant Management ---");
        System.out.println("1. Menu Management");
        System.out.println("2. Customer Management");
        System.out.println("3. Order Management");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    private static void menuManagement() {
        System.out.println("\n--- Menu Management ---");
        System.out.println("1. Add Menu Item");
        System.out.println("2. View Menu Items");
        System.out.println("3. Update Menu Item");
        System.out.println("4. Delete Menu Item");
        System.out.println("5. Back");
        System.out.print("Enter choice: ");
        int c = Main.scanner.nextInt();
        Main.scanner.nextLine();

        switch (c) {
            case 1 -> {
                System.out.print("Enter ID: ");
                int id = Main.scanner.nextInt();
                Main.scanner.nextLine();
                System.out.print("Enter name: ");
                String name = Main.scanner.nextLine();
                System.out.print("Enter price: ");
                double price = Main.scanner.nextDouble();
                Main.scanner.nextLine();
                System.out.print("Enter category: ");
                String category = Main.scanner.nextLine();
                Main.menuService.addMenuItem(new MenuItem(id, name, price, category));
                System.out.println("Menu item added.");
            }
            case 2 -> {
                System.out.println("Menu Items:");
                for (MenuItem m : Main.menuService.getAllMenuItems()) {
                    System.out.println(m);
                }
            }
            case 3 -> {
                System.out.print("Enter ID of item to update: ");
                int id = Main.scanner.nextInt();
                Main.scanner.nextLine();
                System.out.print("Enter new name: ");
                String name = Main.scanner.nextLine();
                System.out.print("Enter new price: ");
                double price = Main.scanner.nextDouble();
                Main.scanner.nextLine();
                System.out.print("Enter new category: ");
                String category = Main.scanner.nextLine();
                Main.menuService.updateMenuItem(id, new MenuItem(id, name, price, category));
                System.out.println("Menu item updated.");
            }
            case 4 -> {
                System.out.print("Enter ID of item to delete: ");
                int id = Main.scanner.nextInt();
                Main.scanner.nextLine();
                Main.menuService.deleteMenuItem(id);
                System.out.println("Menu item deleted.");
            }
            case 5 -> {
                // back to main menu
            }
            default -> System.out.println("Invalid choice, returning to main menu.");
        }
    }

    private static void customerManagement() {
        System.out.println("\n--- Customer Management ---");
        System.out.println("1. Add Customer");
        System.out.println("2. View Customers");
        System.out.println("3. Update Customer");
        System.out.println("4. Delete Customer");
        System.out.println("5. Back");
        System.out.print("Enter choice: ");
        int c = Main.scanner.nextInt();
        Main.scanner.nextLine();

        switch (c) {
            case 1 -> {
                System.out.print("Enter ID: ");
                int id = Main.scanner.nextInt();
                Main.scanner.nextLine();
                System.out.print("Enter name: ");
                String name = Main.scanner.nextLine();
                System.out.print("Enter phone: ");
                String phone = Main.scanner.nextLine();
                Main.customerService.addCustomer(new Customer(id, name, phone));
                System.out.println("Customer added.");
            }
            case 2 -> {
                System.out.println("Customers:");
                for (Customer cust : Main.customerService.getAllCustomers()) {
                    System.out.println(cust);
                }
            }
            case 3 -> {
                System.out.print("Enter ID to update: ");
                int id = Main.scanner.nextInt();
                Main.scanner.nextLine();
                System.out.print("Enter new name: ");
                String name = Main.scanner.nextLine();
                System.out.print("Enter new phone: ");
                String phone = Main.scanner.nextLine();
                Main.customerService.updateCustomer(id, new Customer(id, name, phone));
                System.out.println("Customer updated.");
            }
            case 4 -> {
                System.out.print("Enter ID to delete: ");
                int id = Main.scanner.nextInt();
                Main.scanner.nextLine();
                Main.customerService.deleteCustomer(id);
                System.out.println("Customer deleted.");
            }
            case 5 -> {
                // back
            }
            default -> System.out.println("Invalid choice, returning to main menu.");
        }
    }

    private static void orderManagement() {
        System.out.println("\n--- Order Management ---");
        System.out.println("1. Create Order");
        System.out.println("2. View Orders");
        System.out.println("3. Add Item to Order");
        System.out.println("4. Remove Item from Order");
        System.out.println("5. Cancel Order");
        System.out.println("6. Back");
        System.out.print("Enter choice: ");
        int c = Main.scanner.nextInt();
        Main.scanner.nextLine();

        switch (c) {
            case 1 -> {
                System.out.print("Enter Order ID: ");
                int orderId = Main.scanner.nextInt();
                System.out.print("Enter Customer ID: ");
                int customerId = Main.scanner.nextInt();
                Main.scanner.nextLine();
                Main.orderService.createOrder(new Order(orderId, customerId));
                System.out.println("Order created.");
            }
            case 2 -> {
                System.out.println("Orders:");
                for (Order order : Main.orderService.getAllOrders().values()) {
                    System.out.println(order);
                }
            }
            case 3 -> {
                System.out.print("Enter Order ID: ");
                int orderId = Main.scanner.nextInt();
                Main.scanner.nextLine();
                System.out.print("Enter Menu Item ID to add: ");
                int menuItemId = Main.scanner.nextInt();
                Main.scanner.nextLine();
                // you need to fetch MenuItem by ID — you might add a method in MenuService
                // For now, assume you know the MenuItem object:
                // MenuItem item = ...
                // orderService.addItemToOrder(orderId, item);
                System.out.println("Added item (assuming item object) — implement fetching logic.");
            }
            case 4 -> {
                System.out.print("Enter Order ID: ");
                int orderId = Main.scanner.nextInt();
                Main.scanner.nextLine();
                System.out.print("Enter Menu Item ID to remove: ");
                int menuItemId = Main.scanner.nextInt();
                Main.scanner.nextLine();
                System.out.println("Remove logic not fully implemented — you need to fetch MenuItem and call remove.");
            }
            case 5 -> {
                System.out.print("Enter Order ID to cancel: ");
                int orgId = Main.scanner.nextInt();
                Main.scanner.nextLine();
                Main.orderService.cancelOrder(orgId);
                System.out.println("Order canceled.");
            }
            case 6 -> {
                // back
            }
            default -> System.out.println("Invalid choice, returning to main menu.");
        }
    }
}
