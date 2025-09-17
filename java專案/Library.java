import javax.swing.*;
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;

    // 建構函式：初始化書籍列表
    public Library() {
        books = new ArrayList<>(); // 創建一個空的 ArrayList
    }

    // 新增或更新書籍
    public String addOrUpdateBook(String title, String author, String isbn, int amount) {
        boolean bookExists = false;

        // 檢查書籍是否已經存在（根據 ISBN）
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                // 如果書籍存在，檢查書名和作者是否匹配
                if (book.getTitle().equals(title) && book.getAuthor().equals(author)) {
                    book.addAmount(amount); // 增加書籍數量
                    bookExists = true;
                    return ""; // 回傳空字串，表示操作成功
                } else {
                    // 若書名或作者不匹配，返回錯誤信息
                    return "書名或作者與現有書籍不匹配。";
                }
            }
        }

        // 如果書籍不存在，則新增書籍
        if (!bookExists) {
            books.add(new Book(title, author, isbn, amount));
            return ""; // 回傳空字串，表示操作成功
        }

        return ""; // 預設回傳空字串
    }

    // 返回所有書籍
    public ArrayList<Book> getBooks() {
        return books;
    }
}
