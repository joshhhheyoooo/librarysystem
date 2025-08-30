import java.util.Scanner;

public class LibrarySystem {
    private static Book[][] books = new Book[5][5];
    private static Scanner A = new Scanner(System.in);

    public static void main(String[] args) {
        // Activity 1
        System.out.println("=== Example of library ===");
        Book book1 = new Book("To Kill a Mockingbird", "Harper Lee", 1960, "9780060935467");
        Book book2 = new Book("1984", "George Orwell", 1949, "9780451524935");


        book1.display();
        book2.display();

        // Activity 2
        System.out.println("\n=== Library Menu ===");
        char choice;
        do {
            menu();
            choice = A.next().toUpperCase().charAt(0);

            switch (choice) {
                case 'A':
                    addBook();
                    break;
                case 'S':
                    searchBook();
                    break;
                case 'D':
                    displayBooks();
                    break;
                case 'E':
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 'E');
    }


    private static void menu() {
        System.out.println("\n--- Library Menu ---");
        System.out.println("A - Add Book");
        System.out.println("S - Search Book");
        System.out.println("D - Display Books");
        System.out.println("E - Exit");
        System.out.print("Choose an option: ");
    }


    private static void addBook() {
        A.nextLine();
        System.out.print("Enter row (0-4): ");
        int row = A.nextInt();
        System.out.print("Enter column (0-4): ");
        int col = A.nextInt();
        A.nextLine();

        if (books[row][col] != null) {
            System.out.println("There's already a book in this slot!");
            return;
        }

        System.out.print("Enter title: ");
        String title = A.nextLine();
        System.out.print("Enter author: ");
        String author = A.nextLine();
        System.out.print("Enter year: ");
        int year = A.nextInt();
        A.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = A.nextLine();

        books[row][col] = new Book(title, author, year, isbn);
        System.out.println("Book added successfully!");
    }


    private static void searchBook() {
        A.nextLine();
        System.out.print("Enter book title to search: ");
        String searchTitle = A.nextLine();

        boolean found = false;
        for (int i = 0; i < books.length; i++) {
            for (int j = 0; j < books[i].length; j++) {
                if (books[i][j] != null && books[i][j].getTitle().equalsIgnoreCase(searchTitle)) {
                    System.out.println("Book found at [" + i + "][" + j + "]:");
                    books[i][j].display();
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }


    private static void displayBooks() {
        System.out.println("\n--- Books in Library ---");
        boolean empty = true;
        for (int i = 0; i < books.length; i++) {
            for (int j = 0; j < books[i].length; j++) {
                if (books[i][j] != null) {
                    System.out.println("Position [" + i + "][" + j + "]:");
                    books[i][j].display();
                    empty = false;
                }
            }
        }
        if (empty) {
            System.out.println("No books available in the library yet.");
        }
    }
}