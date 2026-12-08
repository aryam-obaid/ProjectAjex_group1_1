package ajexpackingsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class AjexPackingSystem {

    ArrayList<String[]> requests = new ArrayList<>();
    int nextRequestId = 1;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        AjexPackingSystem system = new AjexPackingSystem();

        System.out.println("Welcome to AJEX Packaging System!");

        int choice;

        do {
            System.out.println("--------------------------------");
            System.out.println("1. Submit Packaging Request");
            System.out.println("2. Track Request");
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
}


