package week_01;

import java.awt.Font;
import javax.swing.*;

public class frm_Menu extends JFrame {
    public frm_Menu() {
        setTitle("LAB 1 - Mã hóa đối xứng cổ điển");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(680, 310);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel("LAB 1 - MÃ HÓA ĐỐI XỨNG CỔ ĐIỂN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setBounds(20, 15, 620, 38);
        add(lblTitle);

        JLabel lblSub = new JLabel("Chọn một bài để mở form tương ứng:");
        lblSub.setBounds(20, 60, 620, 22);
        add(lblSub);

        JButton btn_caesar = new JButton("1.1 Caesar"); btn_caesar.setBounds(20, 95, 200, 30); add(btn_caesar);
        JButton btn_vigenere = new JButton("1.2 Vigenère"); btn_vigenere.setBounds(235, 95, 200, 30); add(btn_vigenere);
        JButton btn_railfence = new JButton("1.3 Rail Fence"); btn_railfence.setBounds(450, 95, 200, 30); add(btn_railfence);

        JButton btn_playfair = new JButton("1.4 Playfair"); btn_playfair.setBounds(20, 140, 200, 30); add(btn_playfair);
        JButton btn_transposition = new JButton("1.5 Transposition"); btn_transposition.setBounds(235, 140, 200, 30); add(btn_transposition);
        JButton btn_autokey = new JButton("1.6 Autokey"); btn_autokey.setBounds(450, 140, 200, 30); add(btn_autokey);

        JButton btn_tonghop = new JButton("Nâng cao 01 - Tổng hợp"); btn_tonghop.setBounds(20, 185, 200, 30); add(btn_tonghop);
        JButton btn_tancong = new JButton("Nâng cao 02 - Tấn công"); btn_tancong.setBounds(235, 185, 200, 30); add(btn_tancong);
        JButton btn_sql = new JButton("Kết nối SQL Server"); btn_sql.setBounds(450, 185, 200, 30); add(btn_sql);

        JLabel lblNote = new JLabel("Mỗi form mở ra là một cửa sổ riêng; đóng form con không làm tắt chương trình.");
        lblNote.setBounds(20, 230, 620, 22);
        add(lblNote);

        btn_caesar.addActionListener(e -> new frm_Caesar().setVisible(true));
        btn_vigenere.addActionListener(e -> new frm_Vigenere().setVisible(true));
        btn_railfence.addActionListener(e -> new frm_RailFence().setVisible(true));
        btn_playfair.addActionListener(e -> new frm_Playfair().setVisible(true));
        btn_transposition.addActionListener(e -> new frm_Transposition().setVisible(true));
        btn_autokey.addActionListener(e -> new frm_Autokey().setVisible(true));
        btn_tonghop.addActionListener(e -> new frm_TongHop().setVisible(true));
        btn_tancong.addActionListener(e -> new frm_TanCong().setVisible(true));
        btn_sql.addActionListener(e -> new frm_KetNoiSQL().setVisible(true));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}