package Codsoft1;

import java.util.Scanner;

public class OnlineReservationSystem {
  public static void main(String args[]) {
	  Scanner sc = new Scanner(System.in);
      Reservation reservation = null;
      String validUser = "admin";
      String validPass = "1234";
      
      System.out.println("=== Welcome to Online Reservation System ===");
      
   // Login Form
      System.out.print("Enter Username: ");
      String user = sc.nextLine();
      System.out.print("Enter Password: ");
      String pass = sc.nextLine();
      
      if (user.equals(validUser) && pass.equals(validPass)) {
          int choice;
          do {
              System.out.println("\n--- Main Menu ---");
              System.out.println("1. Make Reservation");
              System.out.println("2. View Reservation");
              System.out.println("3. Cancel Reservation");
              System.out.println("4. Exit");
              System.out.print("Enter your choice: ");
              choice = sc.nextInt();
              sc.nextLine(); // consume newline

              switch (choice) {
              case 1:
                  reservation = new Reservation();
                  reservation.inputDetails();
                  break;

              case 2:
                  if (reservation != null)
                      reservation.display();
                  else
                      System.out.println("No Reservation Found!");
                  break;

              case 3:
                  if (reservation != null)
                      reservation.CancelTicket();
                  else
                      System.out.println("No Reservation Found to Cancel!");
                  break;

              case 4:
                  System.out.println("Thank you for using the system!");
                  break;

              default:
                  System.out.println("Invalid choice!");
          }
      } while (choice != 4);
  } else {
      System.out.println("Invalid Login! Access Denied.");
  }
}
  }
