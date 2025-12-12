package Views;


import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import src.backend.Dao.NhanVienDAO;
import src.backend.Dto.NhanVienDTO;

public class EditStaff extends JDialog {

    // Khai báo biến
    private RoundedTextField txtName, txtPhone, txtAddress, txtDob;
    private JComboBox<String> combGender, combPosition;
    private JButton btnSave, btnCancel;
    private int maNhanVienCanSua; // Lưu mã NV để cập nhật

    // --- CONSTRUCTOR NHẬN DỮ LIỆU CŨ ---
    public EditStaff(java.awt.Frame parent, boolean modal, NhanVienDTO nv) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        
        // Đổ dữ liệu cũ vào các ô
        fillData(nv);
    }

    private void initComponents() {
        setTitle("Cập Nhật Thông Tin Nhân Viên");
        setSize(500, 600);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);

        Font fontLabel = new Font("Segoe UI", Font.BOLD, 14);
        Font fontText = new Font("Segoe UI", Font.PLAIN, 14);

        // 1. HỌ TÊN
        JLabel lbName = new JLabel("Họ tên:");
        lbName.setBounds(50, 30, 100, 30);
        lbName.setFont(fontLabel);
        add(lbName);
        txtName = new RoundedTextField();
        txtName.setBounds(160, 30, 280, 35);
        add(txtName);

        // 2. SĐT
        JLabel lbPhone = new JLabel("SĐT:");
        lbPhone.setBounds(50, 80, 100, 30);
        lbPhone.setFont(fontLabel);
        add(lbPhone);
        txtPhone = new RoundedTextField();
        txtPhone.setBounds(160, 80, 280, 35);
        add(txtPhone);

        // 3. GIỚI TÍNH
        JLabel lbGender = new JLabel("Giới tính:");
        lbGender.setBounds(50, 130, 100, 30);
        lbGender.setFont(fontLabel);
        add(lbGender);
        combGender = new JComboBox<>(new String[]{"Nam", "Nữ"});
        combGender.setBounds(160, 130, 100, 35);
        combGender.setBackground(Color.WHITE);
        add(combGender);

        // 4. PHÒNG BAN
        JLabel lbPos = new JLabel("Phòng ban:");
        lbPos.setBounds(50, 180, 100, 30);
        lbPos.setFont(fontLabel);
        add(lbPos);
        combPosition = new JComboBox<>(new String[]{"Technical", "Marketing", "Kế toán", "Administrator"});
        combPosition.setBounds(160, 180, 280, 35);
        combPosition.setBackground(Color.WHITE);
        add(combPosition);

        // 5. ĐỊA CHỈ
        JLabel lbAddress = new JLabel("Địa chỉ:");
        lbAddress.setBounds(50, 230, 100, 30);
        lbAddress.setFont(fontLabel);
        add(lbAddress);
        txtAddress = new RoundedTextField();
        txtAddress.setBounds(160, 230, 280, 35);
        add(txtAddress);

        // 6. NGÀY SINH
        JLabel lbDob = new JLabel("Ngày sinh:");
        lbDob.setBounds(50, 280, 100, 30);
        lbDob.setFont(fontLabel);
        add(lbDob);
        JLabel lbHint = new JLabel("(yyyy-mm-dd)");
        lbHint.setBounds(50, 300, 100, 20);
        lbHint.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lbHint.setForeground(Color.GRAY);
        add(lbHint);
        txtDob = new RoundedTextField();
        txtDob.setBounds(160, 280, 280, 35);
        add(txtDob);

        // 7. NÚT BẤM
        btnSave = new JButton("Lưu thay đổi");
        btnSave.setBounds(100, 360, 140, 40);
        btnSave.setBackground(new Color(0, 153, 0)); // Màu xanh lá
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(fontLabel);
        add(btnSave);

        btnCancel = new JButton("Hủy");
        btnCancel.setBounds(280, 360, 120, 40);
        btnCancel.setBackground(new Color(255, 102, 102));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(fontLabel);
        add(btnCancel);

        // Sự kiện Hủy
        btnCancel.addActionListener(e -> dispose());

        // Sự kiện Lưu
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                xuLyCapNhat();
            }
        });
    }

    // Hàm điền dữ liệu cũ vào form
    private void fillData(NhanVienDTO nv) {
        this.maNhanVienCanSua = nv.getMaNV(); // Quan trọng: Lưu mã NV
        txtName.setText(nv.getHoTen());
        txtPhone.setText(nv.getSdt());
        txtAddress.setText(nv.getDiaChi());
        txtDob.setText(nv.getNgaySinh() != null ? nv.getNgaySinh().toString() : "");
        
        // Chọn giới tính
        if (nv.getGioiTinh() != null && (nv.getGioiTinh().equals("Nu") || nv.getGioiTinh().equals("Nữ"))) {
            combGender.setSelectedItem("Nữ");
        } else {
            combGender.setSelectedItem("Nam");
        }

        // Chọn phòng ban (dựa vào Mã PB)
        switch (nv.getMaPB()) {
            case 1: combPosition.setSelectedItem("Technical"); break;
            case 2: combPosition.setSelectedItem("Marketing"); break;
            case 3: combPosition.setSelectedItem("HR"); break;
            case 4: combPosition.setSelectedItem("Sales"); break;
            case 5: combPosition.setSelectedItem("Financial"); break;

        }
    }

    private void xuLyCapNhat() {
        String hoTen = txtName.getText();
        String sdt = txtPhone.getText();
        String diaChi = txtAddress.getText();
        String strNgaySinh = txtDob.getText();
        String gioiTinh = combGender.getSelectedItem().toString();
        String tenPhongBan = combPosition.getSelectedItem().toString();

        if (hoTen.isEmpty() || sdt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên và SĐT không được để trống!");
            return;
        }

        Date sqlNgaySinh = null;
        try {
            sqlNgaySinh = Date.valueOf(strNgaySinh);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ngày sinh sai định dạng (yyyy-mm-dd)!");
            return;
        }

        int maPB = 1;
        switch (tenPhongBan) {
            case "Technical": maPB = 1; break;
            case "Marketing": maPB = 2; break;
            case "HR": maPB = 3; break;
            case "Sales": maPB = 4; break;
            case "Financial": maPB = 5; break;

        }

        // Tạo DTO mới để update
        NhanVienDTO nv = new NhanVienDTO();
        nv.setMaNV(this.maNhanVienCanSua); // Không được quên dòng này
        nv.setHoTen(hoTen);
        nv.setSdt(sdt);
        nv.setDiaChi(diaChi);
        nv.setNgaySinh(sqlNgaySinh);
        nv.setGioiTinh(gioiTinh.equals("Nữ") ? "Nu" : "Nam");
        nv.setMaPB(maPB);

        NhanVienDAO dao = new NhanVienDAO();
        if (dao.update(nv)) {
            JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật thất bại!");
        }
    }
}