package com.business_layer;
import com.base.Customer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
public class CustomerQueueManager {
    private Deque<Customer> queue = new LinkedList<>();
    public void addNormalCustomer(Customer c) {
        queue.addLast(c);
        System.out.println("Query raised successfully");
    }
    public void addVipCustomer(Customer c) {
        queue.addFirst(c);
        System.out.println("Query raised successfully");
    }
    public Customer serveCustomer() {
        if (!queue.isEmpty()) {
            return queue.removeFirst();
        } else {
            return null;
        }
    }
    public static int generateSerialNumber() {
        Random r = new Random();
        int serialNumber = r.nextInt(99999);
        return serialNumber;
    }
    public static String captureTimeDate() {
    	LocalDateTime datetime=LocalDateTime.now();
    	DateTimeFormatter format=DateTimeFormatter.ofPattern("dd/MMM--hh:mm");
    	String formattedDT=datetime.format(format);
    	return formattedDT;
    }
    public void displayCustomers() {
        String RESET = "\u001B[0m";
        String HEADER = "\u001B[1;34m";   
        String ROW = "\u001B[0;32m";      
        String ERROR = "\u001B[0;31m";    
        if (queue.isEmpty())
            System.out.println(ERROR + "No pending queries are there" + RESET);
        else {
            System.out.println(HEADER + "\n--- Customers ---" + RESET);
            System.out.printf(HEADER + "%-20s %-5s %-20s %-20s %-20s%n" + RESET,
                    "Time", "ID", "Name", "Mail", "Query");
            System.out.println(HEADER + "--------------------------------------------------------------------------" + RESET);
            for (Customer c : queue) {
                System.out.printf(ROW + "%-20s %-5d %-20s %-20s %-20s%n" + RESET,
                        c.getTimeStamp(),     // First column
                        c.getSerialNumber(),
                        c.getName(),
                        c.getMailId(),
                        c.getQuery());
            }
        }
    }
}