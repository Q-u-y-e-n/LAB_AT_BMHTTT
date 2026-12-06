package week_01;

import java.awt.Font;
import javax.swing.*;

public class frm_KetNoiSQL extends JFrame {
    private JTextField txt_server, txt_port, txt_database, txt_user;
    private JPasswordField txt_password;
    private JButton btn_test, btn_history;
    private JLabel lbl_status;

    public frm_KetNoiSQL() {
        setTitle("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(490, 360);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel("KẾT NỐI MICROSOFT SQL SERVER");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBounds(20, 15, 440, 34);
        add(lblTitle);

        JLabel l1 = new JLabel("Server:"); l1.setBounds(20, 65, 90, 22); add(l1);
        txt_server = new JTextField("127.0.0.1"); txt_server.setBounds(120, 62, 320, 28); add(txt_server);

        JLabel l2 = new JLabel("Port:"); l2.setBounds(20, 105, 90, 22); add(l2);
        txt_port = new JTextField("14333"); txt_port.setBounds(120, 102, 120, 28); add(txt_port);

        JLabel l3 = new JLabel("Database:"); l3.setBounds(20, 145, 90, 22); add(l3);
        txt_database = new JTextField("LAB1_MaHoaCoDien"); txt_database.setBounds(120, 142, 320, 28); add(txt_database);

        JLabel l4 = new JLabel("User:"); l4.setBounds(20, 185, 90, 22); add(l4);
        txt_user = new JTextField("lab1_user"); txt_user.setBounds(120, 182, 320, 28); add(txt_user);

        JLabel l5 = new JLabel("Password:"); l5.setBounds(20, 225, 90, 22); add(l5);
        txt_password = new JPasswordField(); txt_password.setBounds(120, 222, 320, 28); add(txt_password);

        btn_test = new JButton("Test Connection"); btn_test.setBounds(120, 265, 150, 30); add(btn_test);
        btn_history = new JButton("Xem lịch sử"); btn_history.setBounds(285, 265, 130, 30); add(btn_history);

        lbl_status = new JLabel("Chưa kết nối."); lbl_status.setBounds(20, 305, 440, 35); add(lbl_status);

        btn_test.addActionListener(e -> {
            try {
                int port = Integer.parseInt(txt_port.getText().trim());
                DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                        txt_user.getText().trim(), txt_password.getPassword());
                lbl_status.setText("<html>" + DbConfig.test() + "</html>");
            } catch (Exception ex) {
                DbConfig.clear();
                lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
    }
}