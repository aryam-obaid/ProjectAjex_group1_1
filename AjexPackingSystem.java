package ajexpackingsystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class AjexPackingSystem {

    ArrayList<String[]> requests = new ArrayList<>();
    int nextRequestId = 1;

    // Create Delivery Request data
    // delivery = {deliveryID, requestID, deliveryStatus}
    ArrayList<String[]> deliveries = new ArrayList<>();
    int nextDeliveryId = 1;

    // available stock for each packaging type and size
    HashMap<String, Integer> stock = new HashMap<>();

    public AjexPackingSystem() {
        stock.put(stockKey("Box", "Small"), 50);
        stock.put(stockKey("Box", "Medium"), 40);
        stock.put(stockKey("Box", "Large"), 30);
        stock.put(stockKey("Envelope", "Small"), 60);
        stock.put(stockKey("Envelope", "Medium"), 50);
        stock.put(stockKey("Envelope", "Large"), 40);
    }

    // builds one key for type + size, e.g. "box-large"
    public String stockKey(String type, String size) {
        return type.trim().toLowerCase() + "-" + size.trim().toLowerCase();
    }

    // returns the available stock for a type and size
    public int getStock(String type, String size) {
        Integer available = stock.get(stockKey(type, size));
        return available == null ? 0 : available;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        AjexPackingSystem system = new AjexPackingSystem();

        System.out.println("Welcome to AJEX Packaging System!");

        int choice;

        do {
            System.out.println("--------------------------------");
            System.out.println("1. Submit Packaging Request");
            System.out.println("2. Track Request");
            System.out.println("3. Create Delivery Request (Main Company)");
            System.out.println("4. Deliver Request (Main Company)");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.print(
                        "Enter packaging type (e.g., Box, Envelope): ");
                String type = input.nextLine();

                System.out.print(
                        "Enter packaging size (e.g., Small, Medium, Large): ");
                String size = input.nextLine();

                System.out.print("Enter quantity: ");
                int quantity = input.nextInt();
                input.nextLine();

                boolean result = system.submitPackagingRequest(
                        type, size, quantity);

                if (result) {
                    System.out.println("Request submitted successfully!");
                    System.out.println("Request ID: "
                            + (system.nextRequestId - 1));
                    System.out.println("Request status: Pending");
                } else {
                    System.out.println("Invalid request data.");
                }

            } else if (choice == 2) {

                System.out.print("Enter request ID: ");
                int requestNumber = input.nextInt();
                input.nextLine();

                String result = system.trackRequest(requestNumber);

                System.out.println("Request status: " + result);

            } else if (choice == 3) {

                ArrayList<String[]> pending = system.viewPendingRequests();

                if (pending.isEmpty()) {
                    System.out.println("No pending requests.");
                } else {
                    System.out.println("Pending requests:");
                    for (String[] r : pending) {
                        System.out.println("ID: " + r[0] + " | Type: " + r[1]
                                + " | Size: " + r[2] + " | Quantity: " + r[3]);
                    }

                    System.out.print("Enter request ID to create delivery: ");
                    int requestID = input.nextInt();
                    input.nextLine();

                    String result = system.createDeliveryRequest(requestID);
                    System.out.println(result);
                }
            
            } else if (choice == 4) {
    
                System.out.print("Enter request ID to deliver: ");
                int requestID = input.nextInt();
                input.nextLine();
  
                String result = system.deliverRequest(requestID); 
                System.out.println(result);    

            } else if (choice == 0) {

                System.out.println(
                        "Thank you for using our system.");

            } else {

                System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        input.close();
    }

    // Submit Packaging Request
    public boolean submitPackagingRequest(
            String type, String size, int quantity) {

        if (type == null || type.trim().isEmpty()
                || size == null || size.trim().isEmpty()
                || quantity <= 0) {

            return false;
        }

        String[] request = {
                String.valueOf(nextRequestId),
                type,
                size,
                String.valueOf(quantity),
                "Pending"
        };

        requests.add(request);

        nextRequestId++;

        return true;
    }

    // Track Request
    public String trackRequest(int requestNumber) {

        for (String[] request : requests) {

            if (Integer.parseInt(request[0]) == requestNumber) {
                return request[4];
            }
        }

        return "Request not found";
    }

    // Create Delivery Request

    // returns all requests with status "Pending"
    public ArrayList<String[]> viewPendingRequests() {

        ArrayList<String[]> pending = new ArrayList<>();

        for (String[] request : requests) {
            if (request[4].equals("Pending")) {
                pending.add(request);
            }
        }

        return pending;
    }

    // checks if there is enough stock for the requested type, size and quantity
    public boolean checkStockAvailability(String type, String size, int quantity) {

        return getStock(type, size) >= quantity;
    }

    // creates a delivery request for a pending packaging request
    public String createDeliveryRequest(int requestID) {

        String[] request = null;

        for (String[] r : requests) {
            if (Integer.parseInt(r[0]) == requestID) {
                request = r;
            }
        }

        if (request == null) {
            return "Request not found";
        }

        if (!request[4].equals("Pending")) {
            return "Request is not pending";
        }

        String type = request[1];
        String size = request[2];
        int quantity = Integer.parseInt(request[3]);

        if (!checkStockAvailability(type, size, quantity)) {
            return "Stock not available";
        }

        stock.put(stockKey(type, size), getStock(type, size) - quantity);

        String[] delivery = {
                String.valueOf(nextDeliveryId),
                String.valueOf(requestID),
                "In Progress"
        };

        deliveries.add(delivery);
        request[4] = "In Progress";

        sendConfirmation(nextDeliveryId, requestID);

        nextDeliveryId++;

        return "Delivery request created successfully";
    }

    // sends a confirmation after the delivery request is created
    public void sendConfirmation(int deliveryID, int requestID) {

        System.out.println("Confirmation: Delivery ID " + deliveryID
                + " created for request ID " + requestID);
    }
    // Deliver Request

    public String deliverRequest(int requestID) {

        for (String[] request : requests) {

            if (Integer.parseInt(request[0]) == requestID) {           
                if (!request[4].equals("In Progress")) {             
                    return "Request is not in progress";                          
                }
            
                for (String[] delivery : deliveries) {           
                    
                    if (Integer.parseInt(delivery[1]) == requestID) {                
                        
                        delivery[2] = "Delivered";                   
                        request[4] = "Delivered";
                   
                        return "Request delivered successfully";                
                    }            
                }
            
                return "Delivery request not found";      
            }  
        }
   
        return "Request not found";
    }
}
