
package Views;

import java.awt.CardLayout;
import java.awt.Color;
import javax.swing.JPanel;


public class MainAdmin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainAdmin.class.getName());
    Color defaultColor = new Color(255, 255, 255);
    Color selectedColor = new Color(153, 255, 255);
    CardLayout cardLayout;
    public MainAdmin() {
        initComponents();
        // icon.setText("");
        // icon.setIcon(resizeImage("/images/logo.png", 50, 50));
        
        
        
        btnManagerStaff.setBackground(selectedColor);
        btnManagerTimesheet.setVisible(false);
        btnManagerTimesheet.setBackground(defaultColor);
        btnManagerSalary.setBackground(defaultColor);
        
        cardLayout = (CardLayout) pnMainContent.getLayout();
        pnMainContent.add(new PanelManagerStaff(), "cardStaff");
        pnMainContent.add(new PanelManagerSalary(), "cardSalary");
        cardLayout.show(pnMainContent, "cardStaff");
    }

   
    @SuppressWarnings("unchecked")
    private void initComponents() {

        pnNavBar = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        icon = new javax.swing.JLabel();
        btnManagerStaff = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        btnManagerTimesheet = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        btnManagerSalary = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        btnExit = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        pnMainContent = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));

        pnNavBar.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Sitka Text", 1, 36));
        jLabel1.setText("Admin");

        btnManagerStaff.setBackground(new java.awt.Color(204, 255, 255));
        btnManagerStaff.setForeground(new java.awt.Color(204, 255, 255));

        jLabel4.setFont(new java.awt.Font("Segoe UI Semibold", 2, 20));
        jLabel4.setForeground(new java.awt.Color(0, 153, 255));
        jLabel4.setText("Quản Lý Nhân Viên");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel4MousePressed(evt);
            }
        });

        javax.swing.GroupLayout btnManagerStaffLayout = new javax.swing.GroupLayout(btnManagerStaff);
        btnManagerStaff.setLayout(btnManagerStaffLayout);
        btnManagerStaffLayout.setHorizontalGroup(
            btnManagerStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnManagerStaffLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel4)
                .addContainerGap(19, Short.MAX_VALUE))
        );
        btnManagerStaffLayout.setVerticalGroup(
            btnManagerStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnManagerStaffLayout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(16, 16, 16))
        );

        btnManagerTimesheet.setBackground(new java.awt.Color(255, 255, 255));
        btnManagerTimesheet.setForeground(new java.awt.Color(204, 255, 255));

        jLabel5.setFont(new java.awt.Font("Segoe UI Semibold", 2, 20)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 153, 255));
        jLabel5.setText("Danh sách công");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel5MousePressed(evt);
            }
        });

        javax.swing.GroupLayout btnManagerTimesheetLayout = new javax.swing.GroupLayout(btnManagerTimesheet);
        btnManagerTimesheet.setLayout(btnManagerTimesheetLayout);
        btnManagerTimesheetLayout.setHorizontalGroup(
            btnManagerTimesheetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnManagerTimesheetLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        btnManagerTimesheetLayout.setVerticalGroup(
            btnManagerTimesheetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnManagerTimesheetLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel5)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        btnManagerSalary.setBackground(new java.awt.Color(255, 255, 255));
        btnManagerSalary.setForeground(new java.awt.Color(204, 255, 255));
        btnManagerSalary.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnManagerSalaryMousePressed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI Semibold", 2, 20)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 153, 255));
        jLabel6.setText("Bảng Lương");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel6MousePressed(evt);
            }
        });

        javax.swing.GroupLayout btnManagerSalaryLayout = new javax.swing.GroupLayout(btnManagerSalary);
        btnManagerSalary.setLayout(btnManagerSalaryLayout);
        btnManagerSalaryLayout.setHorizontalGroup(
            btnManagerSalaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnManagerSalaryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        btnManagerSalaryLayout.setVerticalGroup(
            btnManagerSalaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnManagerSalaryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        btnExit.setBackground(new java.awt.Color(255, 51, 51));
        btnExit.setForeground(new java.awt.Color(255, 255, 255));
        btnExit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnExitMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnExitMousePressed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI Semibold", 2, 20));
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Thoát");
        jLabel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnExitMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout btnExitLayout = new javax.swing.GroupLayout(btnExit);
        btnExit.setLayout(btnExitLayout);
        btnExitLayout.setHorizontalGroup(
            btnExitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnExitLayout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(jLabel7)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        btnExitLayout.setVerticalGroup(
            btnExitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnExitLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnNavBarLayout = new javax.swing.GroupLayout(pnNavBar);
        pnNavBar.setLayout(pnNavBarLayout);
        pnNavBarLayout.setHorizontalGroup(
            pnNavBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnNavBarLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(icon, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnNavBarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnNavBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnManagerStaff, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnManagerTimesheet, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnNavBarLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnManagerSalary, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(btnExit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnNavBarLayout.setVerticalGroup(
            pnNavBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnNavBarLayout.createSequentialGroup()
                .addGroup(pnNavBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnNavBarLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(icon, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnNavBarLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel1)))
                .addGap(49, 49, 49)
                .addComponent(btnManagerStaff, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnManagerTimesheet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnManagerSalary, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnExit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
        );

        pnMainContent.setBackground(new java.awt.Color(255, 255, 255));
        pnMainContent.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnNavBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnMainContent, javax.swing.GroupLayout.PREFERRED_SIZE, 879, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnNavBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnMainContent, javax.swing.GroupLayout.DEFAULT_SIZE, 569, Short.MAX_VALUE)
        );

        pnMainContent.getAccessibleContext().setAccessibleName("");

        pack();
    }
    void switchPanel(JPanel panel) {
        btnManagerStaff.setBackground(defaultColor);
        btnManagerTimesheet.setBackground(defaultColor);
        btnManagerSalary.setBackground(defaultColor);

        panel.setBackground(selectedColor);
    }
    private void jLabel4MousePressed(java.awt.event.MouseEvent evt) {
        switchPanel(btnManagerStaff);

        cardLayout.show(pnMainContent, "cardStaff");
    }
    private void jLabel5MousePressed(java.awt.event.MouseEvent evt) {
         switchPanel(btnManagerTimesheet); 
         
         cardLayout.show(pnMainContent, "cardTimesheet");
    }

    private void jLabel6MousePressed(java.awt.event.MouseEvent evt) {
        switchPanel(btnManagerSalary); 
         
         cardLayout.show(pnMainContent, "cardSalary");
    }

    private void btnManagerSalaryMousePressed(java.awt.event.MouseEvent evt) {
        // TODO add your handling code here:
    }

    private void btnExitMousePressed(java.awt.event.MouseEvent evt) {
        // TODO add your handling code here:
    }

    private void btnExitMouseClicked(java.awt.event.MouseEvent evt) {
        // TODO add your handling code here:
        Login login = new Login();
        
        login.setLocationRelativeTo(null);
        login.setVisible(true);
                
        this.dispose();
    }
    
    
    

    
    /* Hàm để ảnh vào*/
    public javax.swing.ImageIcon resizeImage(String imagePath, int width, int height) {
        javax.swing.ImageIcon myIcon = new javax.swing.ImageIcon(getClass().getResource(imagePath));
        java.awt.Image img = myIcon.getImage();
        java.awt.Image newImg = img.getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
        return new javax.swing.ImageIcon(newImg);
    }
    public static void main(String args[]) {
        
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        

        java.awt.EventQueue.invokeLater(() -> new MainAdmin().setVisible(true));
    }

    private javax.swing.JPanel btnExit;
    private javax.swing.JPanel btnManagerSalary;
    private javax.swing.JPanel btnManagerStaff;
    private javax.swing.JPanel btnManagerTimesheet;
    private javax.swing.JLabel icon;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel pnMainContent;
    private javax.swing.JPanel pnNavBar;
}
