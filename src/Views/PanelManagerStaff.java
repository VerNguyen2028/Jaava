package Views;

import javax.swing.table.DefaultTableModel;
import src.backend.Dao.NhanVienDAO;
import src.backend.Dto.NhanVienDTO;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class PanelManagerStaff extends javax.swing.JPanel {
    public PanelManagerStaff() {
        initComponents();
        loadDataFromDB(0);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        MainManagerStaff = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtSearch = new Views.RoundedTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableData = new javax.swing.JTable();
        combbPosition = new javax.swing.JComboBox<>();
        btnEditStaff = new javax.swing.JButton();
        btnAddStaff = new javax.swing.JButton();
        btnEditStaff1 = new javax.swing.JButton();

        MainManagerStaff.setBackground(new java.awt.Color(245, 245, 245));
        MainManagerStaff.setAlignmentX(0.0F);

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 2, 36)); // NOI18N
        jLabel3.setText("Quản Lý Nhân Viên");

        txtSearch.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N

        tableData.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã NV", "Họ và Tên", "Số Điện Thoại", "Dia Chi", "Ngay Sinh", "Phong Ban", "Giới Tính"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tableData);

        combbPosition.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        combbPosition.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Technical", "HR", "Sales", "Financial", "Marketing" }));
        combbPosition.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                filterData(); // Gọi hàm lọc khi người dùng chọn
            }
        });

        btnEditStaff.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btnEditStaff.setText("Chỉnh Sửa");
        btnEditStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditStaffActionPerformed(evt);
            }
        });

        btnAddStaff.setBackground(new java.awt.Color(0, 102, 204));
        btnAddStaff.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        btnAddStaff.setForeground(new java.awt.Color(255, 255, 255));
        btnAddStaff.setText("+ Thêm Nhân Viên");
        btnAddStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddStaffActionPerformed(evt);
            }
        });

        btnEditStaff1.setBackground(new java.awt.Color(255, 51, 51));
        btnEditStaff1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btnEditStaff1.setText("Xóa");
        btnEditStaff1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt); // Gọi hàm xử lý xóa
            }
        });

        javax.swing.GroupLayout MainManagerStaffLayout = new javax.swing.GroupLayout(MainManagerStaff);
        MainManagerStaff.setLayout(MainManagerStaffLayout);
        MainManagerStaffLayout.setHorizontalGroup(
            MainManagerStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainManagerStaffLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 518, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(combbPosition, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEditStaff)
                .addGap(18, 18, 18)
                .addComponent(btnEditStaff1)
                .addContainerGap(22, Short.MAX_VALUE))
            .addGroup(MainManagerStaffLayout.createSequentialGroup()
                .addGroup(MainManagerStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MainManagerStaffLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 846, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(MainManagerStaffLayout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAddStaff)))
                .addContainerGap())
        );
        MainManagerStaffLayout.setVerticalGroup(
            MainManagerStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainManagerStaffLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(MainManagerStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(btnAddStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(MainManagerStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combbPosition, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditStaff1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(13, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 888, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(MainManagerStaff, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 581, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(MainManagerStaff, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
    }

    private void loadDataFromDB() {
        DefaultTableModel model = (DefaultTableModel) tableData.getModel();
        model.setRowCount(0);
        NhanVienDAO dao = new NhanVienDAO();
        ArrayList<NhanVienDTO> list = dao.getAll(); 

        for (NhanVienDTO nv : list) {
            model.addRow(new Object[]{
                nv.getMaNV(),
                nv.getHoTen(),
                nv.getSdt(),
                nv.getDiaChi(),
                (nv.getNgaySinh() != null) ? nv.getNgaySinh().toString() : "",
                nv.getTenPhongBan(),
                nv.getGioiTinh()
            });
        }
    }

    private void btnAddStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddStaffActionPerformed
        
        javax.swing.JFrame parentFrame = (javax.swing.JFrame) javax.swing.SwingUtilities.getWindowAncestor(this);
        AddStaff add = new AddStaff(parentFrame, true);

        add.setVisible(true); 
        loadDataFromDB();
    }
    
    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần xóa!");
            return;
        }

        String maNVStr = tableData.getValueAt(selectedRow, 0).toString();
        int maNV = Integer.parseInt(maNVStr);
        String tenNV = tableData.getValueAt(selectedRow, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(this, 
                "Bạn có chắc chắn muốn xóa nhân viên: " + tenNV + "?", 
                "Xác nhận xóa", 
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            NhanVienDAO dao = new NhanVienDAO();
            if (dao.delete(maNV)) {
                JOptionPane.showMessageDialog(this, "Đã xóa thành công!");
                
                loadDataFromDB();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại! Vui lòng thử lại.");
            }
        }
    }
    // private void btnEditStaffActionPerformed(java.awt.event.ActionEvent evt) {}                                  
    // // Tạm thời để trống, sau này sẽ viết code sửa nhân viên ở đây

    private javax.swing.JPanel MainManagerStaff;
    private javax.swing.JButton btnAddStaff;
    private javax.swing.JButton btnEditStaff;
    private javax.swing.JButton btnEditStaff1;
    private javax.swing.JComboBox<String> combbPosition;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tableData;
    private Views.RoundedTextField txtSearch;

    private void filterData() {
        // 1. Lấy tên phòng ban đang chọn
        String selected = combbPosition.getSelectedItem().toString();
        
        int maPB = 0; // 0 là Tất cả
        switch (selected) {
            case "Technical": maPB = 1; break;
            case "Marketing": maPB = 2; break;
            case "HR": maPB = 3; break;
            case "Sales": maPB = 4; break;
            case "Financial": maPB = 5; break;
            default: maPB = 0; break;
        }

        loadDataFromDB(maPB);
    }

    private void loadDataFromDB(int maPB) {
        DefaultTableModel model = (DefaultTableModel) tableData.getModel();
        model.setRowCount(0); 

        NhanVienDAO dao = new NhanVienDAO();
        ArrayList<NhanVienDTO> list;

        if (maPB == 0) {
            list = dao.getAll();
        } else {
            list = dao.getByPhongBan(maPB);
        }

        for (NhanVienDTO nv : list) {
            model.addRow(new Object[]{
                nv.getMaNV(),
                nv.getHoTen(),
                nv.getSdt(),
                nv.getDiaChi(),
                (nv.getNgaySinh() != null) ? nv.getNgaySinh().toString() : "",
                nv.getTenPhongBan(),
                nv.getGioiTinh()
            });
        }
    }
    private void btnEditStaffActionPerformed(java.awt.event.ActionEvent evt) {
        // 1. Kiểm tra chọn dòng
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần sửa!");
            return;
        }

        // 2. Lấy Mã NV từ bảng
        String maNVStr = tableData.getValueAt(selectedRow, 0).toString();
        int maNV = Integer.parseInt(maNVStr);

        NhanVienDAO dao = new NhanVienDAO();
        NhanVienDTO nv = dao.getById(maNV);

        if (nv != null) {
            javax.swing.JFrame parentFrame = (javax.swing.JFrame) javax.swing.SwingUtilities.getWindowAncestor(this);
            EditStaff edit = new EditStaff(parentFrame, true, nv);
            edit.setVisible(true);

            // 5. Sau khi đóng form, tải lại bảng
            loadDataFromDB(0); 
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy thông tin nhân viên!");
        }
    }
}
