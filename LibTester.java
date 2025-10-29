package Library;

import java.util.Scanner;

public class LibTester {
    public static void main(String[] args) {
        Library lib = new Library();

        // given data
        lib.addBook(new Book("Clean Code", "B001"));
        lib.addBook(new Book("Effective Java", "B002"));
        lib.addBook(new Book("Design Patterns", "B003"));
        lib.addUser(new User("U001", "Ray"));
        lib.addUser(new User("U002", "Sam"));

        Scanner sc = new Scanner(System.in);
        String choice;

        System.out.println("Welcome to the Online Library (demo)");
        // loop menu
        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1) List books");
            System.out.println("2) List users");
            System.out.println("3) Borrow a book");
            System.out.println("4) Return a book");
            System.out.println("5) Check availability");
            System.out.println("6) Skip time (simulate days passing)");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            choice = sc.nextLine().trim();

            // program ends
            if (choice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            }

            switch (choice) {
                case "1": { // books
                    System.out.println("Books:");
                    for (Book b : lib.listAllBooks()) {
                        System.out.println("  " + b.getId() + " | " + b.getTitle()
                                + " | available=" + b.isAvailable());
                    }
                    break;
                }
                case "2": { // users
                    System.out.println("Users:");
                    for (User u : lib.listAllUsers()) {
                        System.out.println("  " + u);
                    }
                    break;
                }
                case "3": { // borrow
                    System.out.print("Enter user ID: ");
                    String uid = sc.nextLine().trim();
                    System.out.print("Enter book ID: ");
                    String bid = sc.nextLine().trim();
                    try {
                        lib.borrowBook(uid, bid);
                    } catch (InvalidBookIDException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }
                case "4": { // return
                    System.out.print("Enter user ID: ");
                    String uid = sc.nextLine().trim();
                    System.out.print("Enter book ID: ");
                    String bid = sc.nextLine().trim();
                    try {
                        lib.returnBook(uid, bid);
                    } catch (InvalidBookIDException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (OverdueBookException e) {
                        // Sprint 3 requirement: show penalty/overdue message
                        System.out.println("Penalty: " + e.getMessage());
                    }
                    break;
                }
                case "5": { // availability
                    System.out.print("Enter book ID: ");
                    String bid = sc.nextLine().trim();
                    boolean ok = lib.isAvailable(bid);
                    System.out.println("Available? " + ok);
                    break;
                } case "6": {
                    System.out.print("Enter number of days to skip: ");
                    String daysStr = sc.nextLine().trim();
                    try {
                        long days = Long.parseLong(daysStr);
                        lib.skipDays(days);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number.");
                    }
                    break;
                }
                default:
                    System.out.println("Unknown choice.");
            }
        }

        sc.close();
    }
}
