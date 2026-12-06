package week_01;

import java.awt.Font;
import javax.swing.*;

public class frm_TanCong extends JFrame {
    private JTextArea txt_cipher, txt_result;
    private JTextField txt_known_plain, txt_known_cipher;
    private JButton btn_bruteforce, btn_frequency, btn_known;
    private JLabel lbl_status;

    public frm_TanCong() {
        setTitle("Phân tích mật mã cổ điển");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(660, 560);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel("PHÂN TÍCH (TẤN CÔNG) MẬT MÃ CỔ ĐIỂN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBounds(20, 15, 600, 34);
        add(lblTitle);

        JLabel l1 = new JLabel("Ciphertext:"); l1.setBounds(20, 60, 120, 22); add(l1);
        txt_cipher = new JTextArea(); txt_cipher.setLineWrap(true);
        JScrollPane sp1 = new JScrollPane(txt_cipher); sp1.setBounds(145, 60, 480, 55); add(sp1);

        btn_bruteforce = new JButton("Brute Force Caesar"); btn_bruteforce.setBounds(145, 125, 170, 30); add(btn_bruteforce);
        btn_frequency = new JButton("Frequency Analysis"); btn_frequency.setBounds(330, 125, 170, 30); add(btn_frequency);

        JLabel l2 = new JLabel("Bản rõ đã biết:"); l2.setBounds(20, 170, 120, 22); add(l2);
        txt_known_plain = new JTextField("HELLO"); txt_known_plain.setBounds(145, 167, 140, 28); add(txt_known_plain);

        JLabel l3 = new JLabel("Bản mã:"); l3.setBounds(300, 170, 60, 22); add(l3);
        txt_known_cipher = new JTextField("RIJVS"); txt_known_cipher.setBounds(365, 167, 140, 28); add(txt_known_cipher);

        btn_known = new JButton("Known Plaintext (Vigenere)"); btn_known.setBounds(145, 205, 220, 30); add(btn_known);

        JLabel l4 = new JLabel("Kết quả:"); l4.setBounds(20, 245, 120, 22); add(l4);
        txt_result = new JTextArea();
        txt_result.setEditable(false);
        txt_result.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane sp2 = new JScrollPane(txt_result); sp2.setBounds(145, 245, 480, 235); add(sp2);

        lbl_status = new JLabel("Sẵn sàng."); lbl_status.setBounds(145, 490, 480, 22); add(lbl_status);

        btn_bruteforce.addActionListener(e -> {
            String cipher = txt_cipher.getText().trim();
            if (cipher.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext.");
                return;
            }
            txt_result.setText(AttackDemos.caesarBruteForce(cipher));
            txt_result.setCaretPosition(0);
            lbl_status.setText("Đã thử đủ 26 khóa Caesar.");
        });

        btn_frequency.addActionListener(e -> {
            String cipher = txt_cipher.getText().trim();
            if (cipher.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext.");
                return;
            }
            txt_result.setText(AttackDemos.frequency(cipher));
            txt_result.setCaretPosition(0);
            lbl_status.setText("Đã thống kê tần suất chữ cái.");
        });

        btn_known.addActionListener(e -> {
            try {
                String key = AttackDemos.knownPlaintext(txt_known_plain.getText(), txt_known_cipher.getText());
                txt_result.setText("Khóa Vigenère suy ra từng vị trí: " + key
                        + "\nNếu khóa ngắn hơn bản rõ, khóa sẽ lặp lại (KEY KEY ...).");
                lbl_status.setText("Khóa suy ra: " + key);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}