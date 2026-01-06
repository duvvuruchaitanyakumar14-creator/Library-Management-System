import java.io.Serializable;

public class Book implements Serializable {

    private int id;
    private String title;
    private String author;
    private int totalCopies;
    private int issuedCopies;

    public Book(int id, String title, String author, int totalCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.issuedCopies = 0;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getIssuedCopies() {
        return issuedCopies;
    }

    public int getAvailableCopies() {
        return totalCopies - issuedCopies;
    }

    // Business logic
    public boolean issueCopy() {
        if (issuedCopies < totalCopies) {
            issuedCopies++;
            return true;
        }
        return false;
    }

    public boolean returnCopy() {
        if (issuedCopies > 0) {
            issuedCopies--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Title: " + title +
               " | Author: " + author +
               " | Total: " + totalCopies +
               " | Issued: " + issuedCopies +
               " | Available: " + getAvailableCopies();
    }
}

