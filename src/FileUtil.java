import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    private static final String FILE_NAME = "books.txt";

    // SAVE books to human-readable text file
    public static void saveBooks(ArrayList<Book> books) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Book b : books) {
                bw.write(
                    b.getId() + "," +
                    b.getTitle() + "," +
                    b.getAuthor() + "," +
                    b.getTotalCopies() + "," +
                    b.getIssuedCopies()
                );
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving books to file.");
        }
    }

    // LOAD books from human-readable text file
    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return books;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String title = data[1];
                String author = data[2];
                int total = Integer.parseInt(data[3]);
                int issued = Integer.parseInt(data[4]);

                Book book = new Book(id, title, author, total);

                // restore issued copies
                for (int i = 0; i < issued; i++) {
                    book.issueCopy();
                }

                books.add(book);
            }

        } catch (Exception e) {
            System.out.println("Error loading books from file.");
        }

        return books;
    }
}




