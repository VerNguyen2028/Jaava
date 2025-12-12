import src.backend.Database.*;
// import javax.swing.SwingUtilities;
import Views.Login;
public class MainApp {
    public static void main(String[] args) {
        // BƯỚC 1: Khởi tạo Database (Tự động tạo DB và Table nếu chưa có)
        DatabaseInitializer.initialize();

        // // BƯỚC 2: Chạy giao diện
        // SwingUtilities.invokeLater(() -> {
        //     new LoginFrame().setVisible(true);
        // });
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Tạo cửa sổ Login và cho hiện lên
                Login loginScreen = new Login();
                loginScreen.setVisible(true);
                
                // Căn giữa màn hình cho đẹp
                loginScreen.setLocationRelativeTo(null); 
            }
        });
    }
}