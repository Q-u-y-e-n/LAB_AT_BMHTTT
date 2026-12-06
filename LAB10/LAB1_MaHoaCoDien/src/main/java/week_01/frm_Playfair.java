package week_01;

import java.awt.Font;
import javax.swing.*;

public class frm_Playfair extends JFrame {
    private JTextArea txt_plaintext, txt_ciphertext, txt_matrix;
    private JTextField txt_key;
    private JButton btn_encrypt, btn_decrypt, btn_open, btn_save, btn_matrix;
    private JLabel lbl_status;

    public frm_Playfair() {
        setTitle("Playfair Cipher");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(680, 530);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel("MẬT MÃ PLAYFAIR");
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

        txt_key = new JTextField("KEYWORD");
        txt_key.setBounds(110, 142, 150, 28);
        add(txt_key);

        JLabel lblHint = new JLabel("Chỉ gồm chữ A-Z, ví dụ KEYWORD");
        lblHint.setBounds(270, 145, 300, 22);
        add(lblHint);

        JLabel lblMat = new JLabel("Key Matrix:");
        lblMat.setBounds(20, 185, 80, 22);
        add(lblMat);

        txt_matrix = new JTextArea();
        txt_matrix.setEditable(false);
        txt_matrix.setFont(new Font("Monospaced", Font.BOLD, 14));
        JScrollPane spMat = new JScrollPane(txt_matrix);
        spMat.setBounds(110, 185, 170, 115);
        add(spMat);

        btn_matrix = new JButton("Generate Key Matrix");
        btn_matrix.setBounds(295, 185, 170, 30);
        add(btn_matrix);

        JLabel lblCipher = new JLabel("Ciphertext:");
        lblCipher.setBounds(20, 315, 80, 22);
        add(lblCipher);

        txt_ciphertext = new JTextArea();
        txt_ciphertext.setLineWrap(true);
        JScrollPane sp2 = new JScrollPane(txt_ciphertext);
        sp2.setBounds(110, 315, 530, 70);
        add(sp2);

        btn_encrypt = new JButton("Encrypt");
        btn_encrypt.setBounds(110, 400, 100, 30);
        add(btn_encrypt);

        btn_decrypt = new JButton("Decrypt");
        btn_decrypt.setBounds(220, 400, 100, 30);
        add(btn_decrypt);

        btn_open = new JButton("Open Ciphertext File");
        btn_open.setBounds(330, 400, 150, 30);
        add(btn_open);

        btn_save = new JButton("Save Ciphertext File");
        btn_save.setBounds(490, 400, 150, 30);
        add(btn_save);

        lbl_status = new JLabel("Sẵn sàng.");
        lbl_status.setBounds(110, 445, 530, 22);
        add(lbl_status);

        btn_matrix.addActionListener(e -> {
            try {
                txt_matrix.setText(PlayfairCipher.getKeyMatrix(txt_key.getText()));
                txt_matrix.setCaretPosition(0);
                lbl_status.setText("Đã tạo ma trận khóa 5x5 (I và J dùng chung ô).");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Khóa không hợp lệ", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_encrypt.addActionListener(e -> {
            String plaintext = txt_plaintext.getText();
            if (plaintext.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
                return;
            }
            try {
                String key = txt_key.getText().trim();
                txt_ciphertext.setText(PlayfairCipher.encrypt(plaintext, key));
                lbl_status.setText("Đã mã hóa Playfair (bỏ dấu cách, J -> I, chèn X).");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_decrypt.addActionListener(e -> {
            String ciphertext = txt_ciphertext.getText();
            if (ciphertext.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
                return;
            }
            try {
                String key = txt_key.getText().trim();
                txt_plaintext.setText(PlayfairCipher.decrypt(ciphertext, key));
                lbl_status.setText("Đã giải mã Playfair (còn ký tự đệm X).");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_open.addActionListener(e -> {
            String path = FileTextIO.openText(this, txt_ciphertext);
            if (path != null) lbl_status.setText("Đã mở tệp: " + path);
        });

        btn_save.addActionListener(e -> {
            String path = FileTextIO.saveText(this, txt_ciphertext, "playfair_ciphertext.txt");
            if (path != null) lbl_status.setText("Đã lưu tệp: " + path);
        });
    }
}