import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class LibraryGUI {
    private static Library library = new Library(); // 宣告 Library 物件
    private static JTable booksTable;  // 用來顯示書籍列表的表格

    // 顯示書籍列表的更新方法
    public static void updateBooksDisplay() {
        ArrayList<Book> books = library.getBooks();
        DefaultTableModel model = (DefaultTableModel) booksTable.getModel();// 取得表格模型
        model.setRowCount(0); // 清空表格內容        
        for (Book book : books) { // 更新表格資料
            model.addRow(new Object[]{
                    book.getTitle(),
                    book.getAuthor(),
                    book.getIsbn(),
                    book.getAmount()
            });
        }
    }

    // 建立 GUI 視窗的元件
    public static JPanel createMainPanel() {
        JPanel panel = new JPanel(); panel.setLayout(null);

        panel.add(new JLabel("書名:")).setBounds(10, 20, 100, 25);
        panel.add(new JLabel("ISBN:")).setBounds(10, 80, 100, 25);
        panel.add(new JLabel("作者:")).setBounds(10, 50, 100, 25);
        panel.add(new JLabel("數量:")).setBounds(10, 110, 120, 25);

        JTextField bookName     = new JTextField(20); bookName  .setBounds(120,  20, 165, 25); panel.add(bookName  ); // 書名輸入欄位
        JTextField authorName   = new JTextField(20); authorName.setBounds(120,  50, 165, 25); panel.add(authorName); // 作者輸入欄位
        JTextField isbnText     = new JTextField(20); isbnText  .setBounds(120,  80, 165, 25); panel.add(isbnText  ); // ISBN輸入欄位
        JTextField amountText   = new JTextField(20); amountText.setBounds(120, 110, 165, 25); panel.add(amountText); // 數量輸入欄位

        JButton addButton  = new JButton("新增書籍"); addButton .setBounds( 10, 140, 120, 25); panel.add(addButton ); // 新增書籍按鈕
        JButton saveButton = new JButton("儲存書籍"); saveButton.setBounds(290, 140, 120, 25); panel.add(saveButton); // 儲存書籍按鈕

        // 設定表格的列名
        String[] columnNames = {"書名", "作者", "ISBN", "數量"};

        // 使用 DefaultTableModel 來設定表格資料
        DefaultTableModel model = new DefaultTableModel(columnNames, 0){
            // 重寫 isCellEditable 方法，讓所有單元格都不能編輯
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  // 所有的單元格都不可編輯
            }
        };
        booksTable = new JTable(model);
        
        // 設定表格的滾動條
        JScrollPane scrollPane = new JScrollPane(booksTable);
        scrollPane.setBounds(10, 180, 450, 150);
        panel.add(scrollPane);

        // 點擊 "新增書籍" 按鈕時，將書籍加入列表並更新顯示
        addButton.addActionListener((ActionEvent e) -> {
            String title  = bookName  .getText();
            String author = authorName.getText();
            String isbn   = isbnText  .getText();
            String amount = amountText.getText();
            int booksAmount;

            try { booksAmount = Integer.parseInt(amount);}
            catch (NumberFormatException ex) {JOptionPane.showMessageDialog(panel, "請輸入有效的數字作為數量。");return;}

            if (!title.isEmpty() && !author.isEmpty() && !isbn.isEmpty() && booksAmount > 0) {
                String result = library.addOrUpdateBook(title, author, isbn, booksAmount);
                if (result.isEmpty()) {
                    JOptionPane.showMessageDialog(panel, "書籍操作成功！");
                    updateBooksDisplay(); // 更新顯示書籍列表
                }
                else JOptionPane.showMessageDialog(panel, result); // 顯示錯誤訊息                
            }
            else JOptionPane.showMessageDialog(panel, "請填寫所有書籍資料。");            
        });

        // 點擊 "儲存書籍" 按鈕時，將書籍資料保存到文件
        saveButton.addActionListener((ActionEvent e) -> {
            FileManager fileManager = new FileManager();
            fileManager.saveBooksToFile(library.getBooks(), "library.txt");
            JOptionPane.showMessageDialog(panel, "書籍已儲存!");
        });
        
        loadBooksFromFile();// 讀取存檔並顯示書籍
        return panel;
    }

    // 讀取書籍資料的方法
    private static void loadBooksFromFile() {
        FileManager fileManager = new FileManager();
        fileManager.loadBooksFromFile(library.getBooks(),"library.txt");  // 從檔案中讀取書籍資料
        updateBooksDisplay();  // 顯示書籍列表
    }
}
