package week_01;

import java.awt.Font;
import javax.swing.*;

public class frm_TongHop extends JFrame {
    private JComboBox<String> cbo_algorithm;
    private JLabel lbl_hint, lbl_status;
    private JTextArea txt_plaintext, txt_ciphertext;
    private JTextField txt_key;
    private JButton btn_encrypt, btn_decrypt, btn_open, btn_save, btn_sql, btn_history;

    public frm_TongHop() {
        setTitle("Chương trình tổng hợp - 6 thuật toán");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(680, 450);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel("CHƯƠNG TRÌNH TỔNG HỢP 6 THUẬT TOÁN CỔ ĐIỂN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBounds(20, 15, 620, 34);
        add(lblTitle);

        JLabel lAlg = new JLabel("Thuật toán:"); lAlg.setBounds(20, 60, 80, 22); add(lAlg);
        cbo_algorithm = new JComboBox<>(CipherTongHop.ALGORITHMS);
        cbo_algorithm.setBounds(110, 57, 200, 28);
        add(cbo_algorithm);

        lbl_hint = new JLabel("Khóa mẫu: 3");
        lbl_hint.setBounds(325, 60, 315, 22);
        add(lbl_hint);

        JLabel lPlain = new JLabel("Plaintext:"); lPlain.setBounds(20, 100, 80, 22); add(lPlain);
        txt_plaintext = new JTextArea(); txt_plaintext.setLineWrap(true);
        JScrollPane sp1 = new JScrollPane(txt_plaintext); sp1.setBounds(110, 100, 530, 70); add(sp1);

        JLabel lKey = new JLabel("Key:"); lKey.setBounds(20, 185, 80, 22); add(lKey);
        txt_key = new JTextField("3"); txt_key.setBounds(110, 182, 200, 28); add(txt_key);

        JLabel lCipher = new JLabel("Ciphertext:"); lCipher.setBounds(20, 225, 80, 22); add(lCipher);
        txt_ciphertext = new JTextArea(); txt_ciphertext.setLineWrap(true);
        JScrollPane sp2 = new JScrollPane(txt_ciphertext); sp2.setBounds(110, 225, 530, 70); add(sp2);

        btn_encrypt = new JButton("Encrypt"); btn_encrypt.setBounds(110, 305, 100, 30); add(btn_encrypt);
        btn_decrypt = new JButton("Decrypt"); btn_decrypt.setBounds(220, 305, 100, 30); add(btn_decrypt);
        btn_open = new JButton("Open File"); btn_open.setBounds(330, 305, 110, 30); add(btn_open);
        btn_save = new JButton("Save File"); btn_save.setBounds(450, 305, 110, 30); add(btn_save);

        btn_sql = new JButton("Kết nối SQL Server"); btn_sql.setBounds(110, 345, 170, 30); add(btn_sql);
        btn_history = new JButton("Xem lịch sử"); btn_history.setBounds(290, 345, 130, 30); add(btn_history);

        lbl_status = new JLabel("Sẵn sàng."); lbl_status.setBounds(110, 385, 530, 22); add(lbl_status);

        cbo_algorithm.addActionListener(e -> {
            String algorithm = (String) cbo_algorithm.getSelectedItem();
            txt_key.setText(CipherTongHop.sampleKey(algorithm));
            lbl_hint.setText("Khóa mẫu: " + CipherTongHop.sampleKey(algorithm));
        });

        btn_encrypt.addActionListener(e -> {
            String algorithm = (String) cbo_algorithm.getSelectedItem();
            String input = txt_plaintext.getText();
            try {
                String result = CipherTongHop.encrypt(algorithm, input, txt_key.getText());
                txt_ciphertext.setText(result);
                String saved = HistoryDao.tryInsert(algorithm, "ENCRYPT", input, result);
                lbl_status.setText("Đã mã hóa " + algorithm + ". " + saved);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_decrypt.addActionListener(e -> {
            String algorithm = (String) cbo_algorithm.getSelectedItem();
            String input = txt_ciphertext.getText();
            try {
                String result = CipherTongHop.decrypt(algorithm, input, txt_key.getText());
                txt_plaintext.setText(result);
                String saved = HistoryDao.tryInsert(algorithm, "DECRYPT", input, result);
                lbl_status.setText("Đã giải mã " + algorithm + ". " + saved);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_open.addActionListener(e -> {
            String path = FileTextIO.openText(this, txt_ciphertext);
            if (path != null) lbl_status.setText("Đã mở tệp: " + path);
        });

        btn_save.addActionListener(e -> {
            String path = FileTextIO.saveText(this, txt_ciphertext, "ciphertext.txt");
            if (path != null) lbl_status.setText("Đã lưu tệp: " + path);
        });

        btn_sql.addActionListener(e -> new frm_KetNoiSQL().setVisible(true));
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
    }
}