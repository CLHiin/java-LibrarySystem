// 定義書籍類別 Book，用於表示圖書館中的一本書
public class Book {
    private String title;          // 書名
    private String author;         // 作者
    private String isbn;           // ISBN 編號
    private int amount;   // 可借閱副本數量

    // 建構函式：用於初始化 Book 類別的實例
    public Book(String title, String author, String isbn, int amount) {
        this.title = title;               // 設定書名
        this.author = author;             // 設定作者
        this.isbn = isbn;                 // 設定 ISBN 編號
        this.amount = amount; // 設定可借閱副本數量
    }

    // Getter 方法：用於獲取書籍的屬性值
    public String getTitle (){ return title; } // 獲取書名
    public String getAuthor(){ return author;} // 獲取作者
    public String getIsbn  (){ return isbn;  } // 獲取 ISBN 編號
    public int    getAmount(){ return amount;} // 獲取可借閱副本數量


    // 更新數量的方法
    public void addAmount(int amount){
        this.amount += amount;
    }
    // 書籍操作方法
    public void borrowBook() { 
        amount--; // 借閱書籍時，減少可借閱副本數量
    }
    public void returnBook() { 
        amount++; // 歸還書籍時，增加可借閱副本數量
    }
}

