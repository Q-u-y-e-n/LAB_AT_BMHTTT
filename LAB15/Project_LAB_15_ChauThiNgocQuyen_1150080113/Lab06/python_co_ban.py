# 1. Biến và chuỗi
ten_bai = "Lab 6"
cong = 8080
print("ten bai:", ten_bai)
print(f"Cong web: {cong}")

#2. Điều kiện if / elif / else
duong_dan = "/admin"
if duong_dan == "/":
    print("Day la trang chu")
elif duong_dan == "/admin": print ("Day la trang quan tri")
else:
    print("Khong tim thay trang")

# 3. Vòng lặp for
for so_cong in [80, 8080, 443]:
    print("kiem tra cong:", so_cong)

# 4. hàm (def) và giá trị trả về (return)

def chao(ten):
    return "xin chao" + ten
print(chao("sinh vien"))

# 5. Từ điển (dict): tra cứu theo khóa

trang ={"/": "index.html", "/admin": "admin.html"}
print(trang.get("/admin"))
print(trang.get("/abc"))

# 6. Bắt lỗi try /except
try:
    so = int("abc")
except ValueError:
    print("Loi: abc khong phai la so")
    
