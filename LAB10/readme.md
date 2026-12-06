# LAB 1: Mã Hóa Đối Xứng Cổ Điển (Java Swing - Maven - Microsoft SQL Server)

Ứng dụng desktop xây dựng bằng **Java 17 (Swing)** quản lý qua **Apache Maven**, cài đặt đầy đủ **6 thuật toán mã hóa đối xứng cổ điển**, tích hợp lưu trữ lịch sử thao tác lên **Microsoft SQL Server** qua JDBC và mô-đun **phân tích/thám mã (Cryptanalysis)**.

---

## 1. Môi trường & Công nghệ Sử dụng

* **Ngôn ngữ & JDK:** Java SE 17 (`maven.compiler.release = 17`)
* **Quản lý dự án:** Apache Maven (`GroupId: vn.edu.lab`, `ArtifactId: LAB1_MaHoaCoDien`, `Package: week_01`)
* **Giao diện người dùng:** Java Swing (`JFrame`, `JTable`, `JComboBox`, `JFileChooser`)
* **Cơ sở dữ liệu:** Microsoft SQL Server Express (`SQLEXPRESS`, cổng TCP `14333`) kết nối qua thư viện `com.microsoft.sqlserver:mssql-jdbc:12.8.1.jre11`

---

## 2. Cấu trúc Thư mục & Thành phần Chương trình (`week_01`)

| Nhóm chức năng | Tên tệp (`.java`) | Vai trò / Nhiệm vụ chính |
| :--- | :--- | :--- |
| **Điều hướng chính** | `frm_Menu.java` | Cửa sổ chính (`main` entry point) điều hướng tới 9 form chức năng con. |
| **Tiện ích I/O** | `FileTextIO.java` | Xử lý hộp thoại mở/lưu tệp văn bản `.txt` chuẩn mã hóa UTF-8 (`openText`, `saveText`). |
| **Bài 1.1 – Caesar** | `CaesarCipher.java`<br>`frm_Caesar.java` | Mã hóa/giải mã dịch vòng bảng chữ cái theo khóa số nguyên $k$ ($C = (P + k) \bmod 26$). |
| **Bài 1.2 – Vigenère** | `VigenereCipher.java`<br>`frm_Vigenere.java` | Mã hóa đa bảng lặp khóa chữ cái `A-Z` ($C_i = (P_i + K_i) \bmod 26$). |
| **Bài 1.3 – Rail Fence** | `RailFenceCipher.java`<br>`frm_RailFence.java` | Mã hóa hoán vị đường zíc-zắc theo số hàng `rails` ($\ge 2$). |
| **Bài 1.4 – Playfair** | `PlayfairCipher.java`<br>`frm_Playfair.java` | Mã hóa thay thế cặp ký tự (digram) trên ma trận khóa $5 \times 5$ (gộp `I/J`, đệm `X/Q`), hỗ trợ hiển thị ma trận khóa. |
| **Bài 1.5 – Transposition** | `TranspositionCipher.java`<br>`frm_Transposition.java` | Mã hóa hoán vị cột theo thứ tự đọc cột nhập dạng hoán vị `1..m` (ví dụ `2,3,1`). |
| **Bài 1.6 – Autokey** | `AutokeyCipher.java`<br>`frm_Autokey.java` | Mã hóa khóa tự sinh nối tiếp bản rõ sau khóa khởi tạo (`Plaintext Autokey`). |
| **Nâng cao 01 – Tổng hợp & SQL** | `CipherTongHop.java`<br>`DbConfig.java`<br>`HistoryDao.java`<br>`frm_TongHop.java`<br>`frm_KetNoiSQL.java`<br>`frm_LichSu.java` | Tích hợp 6 thuật toán trên 1 giao diện thống nhất; quản lý kết nối JDBC tới SQL Server, ghi nhật ký `ENCRYPT`/`DECRYPT` vào bảng `dbo.history` bằng `PreparedStatement` và hiển thị trên `JTable`. |
| **Nâng cao 02 – Thám mã** | `AttackDemos.java`<br>`frm_TanCong.java` | Thực hiện 3 kỹ thuật tấn công: **Brute Force Caesar** (26 khóa kết hợp chấm điểm tần suất tiếng Anh), **Frequency Analysis** (thống kê tần suất chữ cái) và **Known Plaintext** (suy ra khóa Vigenère). |

---

## 3. Hướng dẫn Cài đặt & Chạy Chương trình

### Bước 1: Cấu hình Cơ sở dữ liệu Microsoft SQL Server
1. Mở **SQL Server Configuration Manager** $\rightarrow$ kích hoạt giao thức **TCP/IP** cho instance `SQLEXPRESS` $\rightarrow$ tại tab **IP Addresses (IPAll)**, xóa trống `TCP Dynamic Ports`, đặt **`TCP Port = 14333`** và khởi động lại dịch vụ SQL Server.
2. Mở **SQL Server Management Studio (SSMS)** $\rightarrow$ bật chế độ xác thực hỗn hợp (**SQL Server and Windows Authentication mode**) và khởi động lại server.
3. Thực thi kịch bản SQL khởi tạo cơ sở dữ liệu `LAB1_MaHoaCoDien`, bảng `dbo.history` và tài khoản `lab1_user`:
   ```sql
   IF DB_ID(N'LAB1_MaHoaCoDien') IS NULL
       CREATE DATABASE [LAB1_MaHoaCoDien];
   GO
   USE [LAB1_MaHoaCoDien];
   GO
   IF OBJECT_ID(N'dbo.history', N'U') IS NULL
   BEGIN
       CREATE TABLE dbo.history (
           id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
           created_at DATETIME2(0) NOT NULL DEFAULT SYSDATETIME(),
           algorithm NVARCHAR(50) NOT NULL,
           operation VARCHAR(10) NOT NULL,
           input_text NVARCHAR(MAX) NOT NULL,
           result_text NVARCHAR(MAX) NOT NULL,
           CONSTRAINT CK_lab1_operation CHECK (operation IN ('ENCRYPT', 'DECRYPT'))
       );
   END;
   GO

   USE [master];
   GO
   IF NOT EXISTS (SELECT 1 FROM sys.sql_logins WHERE name = N'lab1_user')
       CREATE LOGIN [lab1_user] WITH PASSWORD = 'LabUser@2026', CHECK_POLICY = ON, CHECK_EXPIRATION = OFF;
   GO
   USE [LAB1_MaHoaCoDien];
   GO
   IF NOT EXISTS (SELECT 1 FROM sys.database_principals WHERE name = N'lab1_user')
       CREATE USER [lab1_user] FOR LOGIN [lab1_user];
   GO
   GRANT SELECT, INSERT, DELETE ON OBJECT::dbo.history TO [lab1_user];
   GO