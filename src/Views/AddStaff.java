
package Views;
import src.backend.Dao.NhanVienDAO;
import src.backend.Dto.NhanVienDTO;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.sql.Date;

public class AddStaff extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AddStaff.class.getName());

    
    public AddStaff() {
        initComponents();
    }

    public AddStaff(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtAcc = new Views.RoundedTextField();
        txtName = new Views.RoundedTextField();
        txtPhone = new Views.RoundedTextField();
        combGender = new javax.swing.JComboBox<>();
        txtPass = new Views.RoundedTextField();
        combPosition = new javax.swing.JComboBox<>();
        btnAdd = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        JLabel lbAddress = new JLabel("Địa chỉ:");
        lbAddress.setBounds(50, 230, 100, 30);
        add(lbAddress);

        JLabel lbDob = new JLabel("Ngày sinh:");
        lbDob.setBounds(50, 280, 100, 30);
        add(lbDob);
        
        // JLabel lbDobHint = new JLabel("(yyyy-mm-dd)");
        // lbDobHint.setBounds(50, 300, 100, 30);
        // lbDobHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        // lbDobHint.setForeground(Color.GRAY);
        // add(lbDobHint);

        txtDob = new RoundedTextField();
        txtDob.setBounds(160, 280, 280, 35);
        add(txtDob);

        txtAddress = new RoundedTextField();
        txtAddress.setBounds(160, 230, 280, 35);
        add(txtAddress);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(500, 565));

        jLabel1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 36));
        jLabel1.setText("Thông Tin Nhân Viên");

        jLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18));
        jLabel2.setText("Tên Nhân Viên:");

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18));
        jLabel3.setText("Tài Khoản:");

        jLabel4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); 
        jLabel4.setText("Mật Khẩu:");

        jLabel5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); 
        jLabel5.setText("Giới Tính:");

        jLabel6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18));
        jLabel6.setText("Chức Vụ:");

        jLabel7.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18));
        jLabel7.setText("Số Điện Thoại:");

        txtAcc.setText("");

        txtName.setText("");

        txtPhone.setText("");

        combGender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nam", "Nu" }));

        txtPass.setText("");

        combPosition.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Technical", "Marketing", "HR", "Sales", "Financial" }));

        btnAdd.setBackground(new java.awt.Color(0, 102, 204));
        btnAdd.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18));
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("Thêm");

        btnBack.setBackground(new java.awt.Color(255, 51, 51));
        btnBack.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18));
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Thoát");
        btnBack.setBorder(null);

        btnAdd.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btnAddActionPerformed(evt);
        }
    });

    btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dispose(); 
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        
        // --- HORIZONTAL GROUP (CHIỀU NGANG) ---
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    // Hàng chứa Tiêu đề và các ô nhập liệu
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAcc, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPass, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                            // --- MỚI: Thêm ô nhập Địa chỉ và Ngày sinh ---
                            .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDob, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    
                    // Hàng chứa Label (Nhãn) bên trái
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2) // Tên NV
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel3) // Tài khoản
                                .addComponent(jLabel4)) // Mật khẩu
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7) // SĐT
                                    // --- MỚI: Thêm nhãn Địa chỉ và Ngày sinh ---
                                    .addComponent(lbAddress) 
                                    .addComponent(lbDob)
                                    
                                    // Hàng chứa ComboBox và Nút bấm
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jLabel6) // Chức vụ
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(combPosition, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(59, 59, 59)
                                                .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(54, 54, 54)
                                                .addComponent(jLabel5) // Giới tính
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(combGender, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(90, 90, 90)
                                                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(jLabel1))) // Tiêu đề lớn
                .addContainerGap(70, Short.MAX_VALUE))
        );

        // --- VERTICAL GROUP (CHIỀU DỌC) ---
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(jLabel1)
                .addGap(27, 27, 27)
                // Tên NV
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                // Tài khoản
                .addComponent(jLabel3)
                .addGap(2, 2, 2)
                .addComponent(txtAcc, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                // Mật khẩu
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPass, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                // SĐT
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                
                // --- MỚI: Địa chỉ ---
                .addComponent(lbAddress)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                
                // --- MỚI: Ngày sinh ---
                .addComponent(lbDob)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtDob, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)

                // Hàng ComboBox (Chức vụ & Giới tính)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(combGender, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(combPosition, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                
                // Hàng Nút bấm (Thêm & Thoát)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(53, 53, 53))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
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

        java.awt.EventQueue.invokeLater(() -> new AddStaff().setVisible(true));
    }

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {                                     
        String hoTen = txtName.getText();
        String sdt = txtPhone.getText();
        String gioiTinh = combGender.getSelectedItem().toString();
        String tenPhongBan = combPosition.getSelectedItem().toString();
        String diachi = txtAddress.getText();
        String ngaySinh = txtDob.getText();
        if (hoTen.isEmpty() || sdt.isEmpty() || diachi.isEmpty() || ngaySinh.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        NhanVienDTO nv = new NhanVienDTO();
        nv.setHoTen(hoTen);
        nv.setSdt(sdt);
        String gender = "Nam";
        if(gioiTinh.equals("Nu")) {
            gender = "Nu";
        }
        nv.setGioiTinh(gender);
        int maPB = 1;
        switch (tenPhongBan) {
            case "Technical":
                maPB = 1;
                break;
            case "Marketing":
                maPB = 2;
                break;
            case "HR":
                maPB = 3;
                break;
            case "Sales":
                maPB = 4;
                break;
            case "Financial":
                maPB = 5;
                break;
            default:
                maPB = 1;
        }
        nv.setMaPB(maPB);

        java.sql.Date sqlNgaySinh = null;
        try {
            sqlNgaySinh = java.sql.Date.valueOf(ngaySinh);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ngày sinh không hợp lệ! Vui lòng nhập theo định dạng: yyyy-MM-dd (Ví dụ: 1995-10-20)");
            return; 
        }
        nv.setDiaChi(diachi);
        nv.setNgaySinh(sqlNgaySinh);

        NhanVienDAO dao = new NhanVienDAO();
        if (dao.add(nv)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Thêm thành công!");
            this.dispose();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Thêm thất bại!");
        }
    }

    

    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JComboBox<String> combGender;
    private javax.swing.JComboBox<String> combPosition;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private Views.RoundedTextField txtAcc;
    private Views.RoundedTextField txtName;
    private Views.RoundedTextField txtPass;
    private Views.RoundedTextField txtPhone;
    private RoundedTextField txtAddress; // Mới thêm
    private RoundedTextField txtDob;
}
