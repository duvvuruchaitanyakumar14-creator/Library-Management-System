import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;

    public Library() {
        books = FileUtil.loadBooks();
    }

    /* ================= ADMIN FUNCTIONS ================= */

    public void addBook(Book book) {
        books.add(book);
        FileUtil.saveBooks(books);
        System.out.println("Book added successfully.");
    }

    public void deleteBook(int id) {
    for (int i = 0; i < books.size(); i++) {
        if (books.get(i).getId() == id) {
            books.remove(i);
            FileUtil.saveBooks(books);
            System.out.println("Book deleted successfully.");
            return;
        }
    }
    System.out.println("Book not found.");
}

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void issueBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (b.issueCopy()) {
                    FileUtil.saveBooks(books);
                    System.out.println("Book issued successfully.");
                } else {
                    System.out.println("No copies available.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (b.returnCopy()) {
                    FileUtil.saveBooks(books);
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("No issued copies to return.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    /* ================= CUSTOMER FUNCTIONS ================= */

    public void searchBookByTitle(String title) {
        boolean found = false;

        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println("----- Book Details -----");
                System.out.println("Title      : " + b.getTitle());
                System.out.println("Author     : " + b.getAuthor());
                System.out.println("Total      : " + b.getTotalCopies());
                System.out.println("Issued     : " + b.getIssuedCopies());
                System.out.println("Available  : " + b.getAvailableCopies());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }
}

