package week_01;

import java.awt.Font;
import javax.swing.*;

public class frm_LichSu extends JFrame {
    private JTable tbl_history;
    private JButton btn_refresh;
    private JLabel lbl_status;

    public frm_LichSu() {
        setTitle("Lịch sử thao tác (SQL Server)");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 410);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel("LỊCH SỬ THAO TÁC - BẢNG DBO.HISTORY");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBounds(20, 15, 750, 34);
        add(lblTitle);

        tbl_history = new JTable();
        JScrollPane sp = new JScrollPane(tbl_history);
        sp.setBounds(20, 60, 745, 260);
        add(sp);

        btn_refresh = new JButton("Tải lại");
        btn_refresh.setBounds(20, 330, 110, 30);
        add(btn_refresh);

        lbl_status = new JLabel("Đang tải...");
        lbl_status.setBounds(145, 334, 620, 22);
        add(lbl_status);

        tbl_history.setModel(HistoryDao.emptyModel());
        loadData();

        btn_refresh.addActionListener(e -> loadData());
    }

    private void loadData() {
        try {
            tbl_history.setModel(HistoryDao.loadLatest(50));
            lbl_status.setText("Đã tải " + tbl_history.getRowCount() + " dòng mới nhất từ dbo.history.");
        } catch (java.sql.SQLException ex) {
            lbl_status.setText("Không đọc được lịch sử: " + ex.getMessage());
        }
    }
}