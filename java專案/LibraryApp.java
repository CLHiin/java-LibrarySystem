import javax.swing.*;

public class LibraryApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("圖書館管理系統");
        frame.setSize(500, 400);  // 設定視窗大小
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // 設定關閉視窗時退出程式

        // 創建並設置 GUI 主面板
        JPanel panel = LibraryGUI.createMainPanel();
        frame.add(panel);

        frame.setVisible(true);  // 顯示視窗
    }
}
