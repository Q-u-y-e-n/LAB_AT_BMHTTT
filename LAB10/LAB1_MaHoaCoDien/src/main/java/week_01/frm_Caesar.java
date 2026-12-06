package week_01;

import java.awt.Font;
import javax.swing.*;

public class frm_Caesar extends JFrame {
    private JTextArea txt_plaintext;
    private JTextField txt_key;
    private JTextArea txt_ciphertext;
    private JButton btn_encrypt, btn_decrypt, btn_open, btn_save;
    private JLabel lbl_status;

    public frm_Caesar() {
        setTitle("Caesar Cipher");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(680, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel("MẬT MÃ CAESAR");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBounds(20, 15, 570, 34);
        add(lblTitle);

        JLabel lblPlain = new JLabel("Plaintext:");
        lblPlain.setBounds(20, 60, 80, 22);
        add(lblPlain);

        txt_plaintext = new JTextArea();
        txt_plaintext.setLineWrap(true);
        JScrollPane sp1 = new JScrollPane(txt_plaintext);
        sp1.setBounds(110, 60, 530, 70);
        add(sp1);

        JLabel lblKey = new JLabel("Key:");
        lblKey.setBounds(20, 145, 80, 22);
        add(lblKey);

        txt_key = new JTextField("3");
        txt_key.setBounds(110, 142, 150, 28);
        add(txt_key);

        JLabel lblHint = new JLabel("Số nguyên, ví dụ 3");
        lblHint.setBounds(270, 145, 300, 22);
        add(lblHint);

        JLabel lblCipher = new JLabel("Ciphertext:");
        lblCipher.setBounds(20, 185, 80, 22);
        add(lblCipher);

        txt_ciphertext = new JTextArea();
        txt_ciphertext.setLineWrap(true);
        JScrollPane sp2 = new JScrollPane(txt_ciphertext);
        sp2.setBounds(110, 185, 530, 70);
        add(sp2);

        btn_encrypt = new JButton("Encrypt");
        btn_encrypt.setBounds(110, 270, 100, 30);
        add(btn_encrypt);

        btn_decrypt = new JButton("Decrypt");
        btn_decrypt.setBounds(220, 270, 100, 30);
        add(btn_decrypt);

        btn_open = new JButton("Open Ciphertext File");
        btn_open.setBounds(330, 270, 150, 30);
        add(btn_open);

        btn_save = new JButton("Save Ciphertext File");
        btn_save.setBounds(490, 270, 150, 30);
        add(btn_save);

        lbl_status = new JLabel("Sẵn sàng.");
        lbl_status.setBounds(110, 315, 530, 22);
        add(lbl_status);

        // Sự kiện nút Encrypt
        btn_encrypt.addActionListener(e -> {
            String plaintext = txt_plaintext.getText();
            if (plaintext.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
                return;
            }
            try {
                int key = Integer.parseInt(txt_key.getText().trim());
                txt_ciphertext.setText(CaesarCipher.encrypt(plaintext, key));
                lbl_status.setText("Đã mã hóa với khóa k = " + key + ".");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Khóa Caesar phải là số nguyên, ví dụ 3.",
                        "Khóa không hợp lệ", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Sự kiện nút Decrypt
        btn_decrypt.addActionListener(e -> {
            String ciphertext = txt_ciphertext.getText();
            if (ciphertext.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
                return;
            }
            try {
                int key = Integer.parseInt(txt_key.getText().trim());
                txt_plaintext.setText(CaesarCipher.decrypt(ciphertext, key));
                lbl_status.setText("Đã giải mã với khóa k = " + key + ".");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Khóa Caesar phải là số nguyên, ví dụ 3.",
                        "Khóa không hợp lệ", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Sự kiện Open / Save
        btn_open.addActionListener(e -> {
            String path = FileTextIO.openText(this, txt_ciphertext);
            if (path != null) lbl_status.setText("Đã mở tệp: " + path);
        });

        btn_save.addActionListener(e -> {
            String path = FileTextIO.saveText(this, txt_ciphertext, "caesar_ciphertext.txt");
            if (path != null) lbl_status.setText("Đã lưu tệp: " + path);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Caesar().setVisible(true));
    }
}