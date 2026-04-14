package com.service_layer;
import com.base.Customer;
import com.business_layer.CustomerQueueManager;
import com.validation_layer.DataValidation;
import java.util.Scanner;
public class CustomerMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CustomerQueueManager manager = new CustomerQueueManager();
        int choice;
        do {
            System.out.println("\n===== CUSTOMER SERVICE MENU =====");
            System.out.println("1. Add Normal Customer");
            System.out.println("2. Add VIP Customer");
            System.out.println("3. Serve Customer");
            System.out.println("4. List All Customers");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                case 2:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    if (!DataValidation.isValidPhone(phone)) {
                        System.out.println("Invalid phone number!");
                        break;
                    }
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    if (!DataValidation.isValidEmail(email)) {
                        System.out.println("Invalid email!");
                        break;
                    }
                    System.out.print("Enter Query: ");
                    String query = sc.nextLine();
                    Customer customer = new Customer(
                            name, id, phone, email, query,
                            (choice == 2)
                    );
                    if (choice == 1) {
                        manager.addNormalCustomer(customer);
                    } else {
                        manager.addVipCustomer(customer);
                    }
                    break;
                case 3:
                    Customer served = manager.serveCustomer();
                    if (served != null) {
                        System.out.println("Serving: " + served);
                    } else {
                        System.out.println("No customers in queue.");
                    }
                    break;
                case 4:
                    manager.displayCustomers();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
        sc.close();
    }
}