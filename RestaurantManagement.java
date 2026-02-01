import java.util.ArrayList;
import java.util.Scanner;

class OrderItem {
    String name;
    int quantity;
    int price;

    OrderItem(String name, int quantity, int price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    int getTotal() {
        return quantity * price;
    }
}

public class RestaurantManagement {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<OrderItem> orderList = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        System.out.println("================================");
        System.out.println("     WELCOME TO FOOD PLAZA      ");
        System.out.println("================================");

        while (true) {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Idli   - Rs.30");
            System.out.println("2. Dosa   - Rs.50");
            System.out.println("3. Vada   - Rs.40");
            System.out.println("4. Poori  - Rs.45");
            System.out.println("5. Exit & Generate Bill");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> takeOrder("Idli", 30);
                case 2 -> takeOrder("Dosa", 50);
                case 3 -> takeOrder("Vada", 40);
                case 4 -> takeOrder("Poori", 45);
                case 5 -> {
                    generateBill();
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    static void takeOrder(String itemName, int price) {
        System.out.print("Enter quantity for " + itemName + ": ");
        int qty = sc.nextInt();

        orderList.add(new OrderItem(itemName, qty, price));
        System.out.println(itemName + " added successfully!");
    }

    static void generateBill() {
        int grandTotal = 0;

        System.out.println("\n================================");
        System.out.println("            FINAL BILL          ");
        System.out.println("================================");
        System.out.println("Item\tQty\tPrice\tTotal");

        for (OrderItem item : orderList) {
            System.out.println(item.name + "\t" + item.quantity + "\tRs." + item.price + "\tRs." + item.getTotal());
            grandTotal += item.getTotal();
        }

        System.out.println("--------------------------------");
        System.out.println("Grand Total: Rs." + grandTotal);
        System.out.println("Thank you! Visit Again");
    }
}
