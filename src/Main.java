import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== LIBRARY SYSTEM ====");
            System.out.println("1. Administrator");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    adminMenu(library, sc);
                    break;

                case 2:
                    customerMenu(library, sc);
                    break;

                case 3:
                    System.out.println("Exiting system.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    /* ================= ADMIN MENU ================= */

    private static void adminMenu(Library library, Scanner sc) {

        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Total Copies: ");
                    int total = sc.nextInt();

                    library.addBook(new Book(id, title, author, total));
                    break;

                case 2:
                    library.displayAllBooks();
                    break;

                case 3:
                    System.out.print("Book ID to issue: ");
                    library.issueBook(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Book ID to return: ");
                    library.returnBook(sc.nextInt());
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    /* ================= CUSTOMER MENU ================= */

    private static void customerMenu(Library library, Scanner sc) {

        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. Search Book by Title");
            System.out.println("2. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    library.searchBookByTitle(title);
                    break;

                case 2:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}

