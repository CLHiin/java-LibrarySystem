import java.io.*;
import java.util.List;

public class FileManager {

    // 將書籍列表保存到檔案中
    public void saveBooksToFile(List<Book> books, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Book book : books) {
                writer.write(book.getTitle() + "," + book.getAuthor() + "," + book.getIsbn() + "," + book.getAmount());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 從檔案中讀取書籍列表 
    public void loadBooksFromFile(List<Book> books, String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    String title = data[0];
                    String author = data[1];
                    String isbn = data[2];
                    int availableCopies = Integer.parseInt(data[3]);
                    books.add(new Book(title, author, isbn, availableCopies));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
