
package Lab;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

// Custom Exceptions

class MenuNotFoundException extends Exception {
    public MenuNotFoundException(String message) {
        super(message);
    }
}

class DuplicateMenuException extends Exception {
    public DuplicateMenuException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

// Restaurant Class

class Restaurant {

    int menuId;
    String menuName;
    String category;
    double price;
    int quantity;

    Restaurant(int menuId, String menuName, String category,
               double price, int quantity) {

        this.menuId = menuId;
        this.menuName = menuName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    void display() {
        System.out.println("Menu ID: " + menuId);
        System.out.println("Menu Name: " + menuName);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("----------------------------");
    }
}

// Main Class

public class RestaurantManagement {

    static HashMap<Integer, Restaurant> rest = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Menu

    static void addMenu() throws DuplicateMenuException,
            InvalidPriceException {

        System.out.print("Enter Menu ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (rest.containsKey(id)) {
            throw new DuplicateMenuException("Menu ID already exists!");
        }

        System.out.print("Enter Menu Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (quantity < 0) {
            throw new IllegalArgumentException("Invalid quantity!");
        }

        System.out.print("Enter Menu Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Menu price must be greater than zero!");
        }

        Restaurant r = new Restaurant(id, name, category, price, quantity);

        rest.put(id, r);

        System.out.println("Menu added successfully!");
    }

    // Display All Menus

    static void displayMenus() {

        if (rest.isEmpty()) {
            System.out.println("No menus available!");
            return;
        }

        for (Map.Entry<Integer, Restaurant> entry : rest.entrySet()) {
            entry.getValue().display();
        }
    }

    // Search Menu

    static void searchMenu() throws MenuNotFoundException {

        System.out.print("Enter Menu ID: ");
        int id = sc.nextInt();

        if (!rest.containsKey(id)) {
            throw new MenuNotFoundException("Menu not found!");
        }

        rest.get(id).display();
    }

    // Update Menu

    static void updateMenu() throws MenuNotFoundException,
            InvalidPriceException {

        System.out.print("Enter Menu ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!rest.containsKey(id)) {
            throw new MenuNotFoundException("Menu not found!");
        }

        Restaurant r = rest.get(id);

        System.out.print("Enter New Menu Name: ");
        r.menuName = sc.nextLine();

        System.out.print("Enter New Category: ");
        r.category = sc.nextLine();

        System.out.print("Enter New Quantity: ");
        r.quantity = sc.nextInt();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException("Invalid price!");
        }

        r.price = price;

        System.out.println("Menu updated successfully!");
    }

    // Delete Menu

    static void deleteMenu() throws MenuNotFoundException {

        System.out.print("Enter Menu ID: ");
        int id = sc.nextInt();

        if (!rest.containsKey(id)) {
            throw new MenuNotFoundException("Menu not found!");
        }

        rest.remove(id);

        System.out.println("Menu deleted successfully!");
    }

    // Search By Category

    static void searchByCategory() {

        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        boolean found = false;

        for (Restaurant r : rest.values()) {

            if (r.category.equalsIgnoreCase(category)) {
                r.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No menus found in this category!");
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        int choice = 0;

        do {
            try {

                System.out.println("\n===== RESTAURANT MENU MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Menu");
                System.out.println("2. Display All Menus");
                System.out.println("3. Search Menu");
                System.out.println("4. Update Menu");
                System.out.println("5. Delete Menu");
                System.out.println("6. Search By Category");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addMenu();
                        break;

                    case 2:
                        displayMenus();
                        break;

                    case 3:
                        searchMenu();
                        break;

                    case 4:
                        updateMenu();
                        break;

                    case 5:
                        deleteMenu();
                        break;

                    case 6:
                        searchByCategory();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (MenuNotFoundException |
                     DuplicateMenuException |
                     InvalidPriceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
