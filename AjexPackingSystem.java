/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ajexpackingsystem;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author SC-2024
 */
public class AjexPackingSystem {

    /**
     * @param args the command line arguments
     */
    ArrayList<String[]> requests = new ArrayList<>();
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        AjexPackingSystem system = new AjexPackingSystem();

        System.out.println("Welcome to AJEX Packaging System!");
        System.out.println("--------------------------------");
        System.out.println("1. Submit Packaging Request");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {

            System.out.print("Enter packaging type: ");
            String type = input.nextLine();

            System.out.print("Enter packaging size: ");
            String size = input.nextLine();

            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();

            boolean result = system.submitPackagingRequest(
                    type, size, quantity);

            if (result == true) {
                System.out.println("Request submitted successfully!");
                System.out.println("Request status: Pending");
            } else {
                System.out.println("Invalid request data.");
            }

        } else if (choice == 0) {
            System.out.println("Thank you for using our system.");
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public boolean submitPackagingRequest(String type, String size, int quantity) {

        if (type == null || type.isEmpty()
                || size == null || size.isEmpty()
                || quantity <= 0) {

            return false;
        }

        String[] request = {
            type,
            size,
            String.valueOf(quantity),
            "Pending"
        };

        requests.add(request);

        return true;
    }
}
