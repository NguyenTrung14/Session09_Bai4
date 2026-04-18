# Phần 1 - Phân tích & Đề xuất đa giải pháp

Trong bài toán Wizard Form 3 bước, dữ liệu nhập ở Bước 1 phải được giữ lại để dùng tiếp ở Bước 2 và Bước 3, sau đó mới lưu vào database một lần duy nhất.

Có 2 giải pháp chính:

## Giải pháp 1: Dùng input hidden trong HTML

### Ý tưởng
Sau khi người dùng nhập xong Bước 1, server trả về trang Bước 2 và nhúng lại dữ liệu Bước 1 vào các thẻ:

<input type="hidden" ...>

Khi submit Bước 2, toàn bộ dữ liệu của Bước 1 + Bước 2 tiếp tục được gửi sang Bước 3 dưới dạng form.

### Cách hoạt động
- Bước 1 nhập thông tin cá nhân
- Sang Bước 2, dữ liệu Bước 1 được nhét vào hidden input
- Sang Bước 3, dữ liệu Bước 1 và Bước 2 tiếp tục được đẩy qua hidden input
- Khi bấm Hoàn tất, server nhận toàn bộ dữ liệu và lưu DB

### Ưu điểm
- Không giữ dữ liệu trên RAM server
- Dễ hiểu, không phụ thuộc session
- Không lo tồn đọng dữ liệu rác trên server khi người dùng bỏ ngang

### Nhược điểm
- Dữ liệu nằm trong HTML nên người dùng có thể F12 và sửa
- Không an toàn nếu dữ liệu quan trọng
- Form nhiều trường sẽ rất dài và khó bảo trì

---

## Giải pháp 2: Dùng @SessionAttributes trong Spring MVC

### Ý tưởng
Dữ liệu của form được giữ tạm trong session phía server trong suốt quá trình đi qua 3 bước.

Spring sẽ lưu object form vào session, các bước sau chỉ cần cập nhật thêm dữ liệu vào object đó. Đến Bước 3 mới lưu DB.

### Cách hoạt động
- Bước 1 tạo object đăng ký
- Object này được giữ trong session nhờ @SessionAttributes
- Bước 2 lấy lại object đó và bổ sung thông tin gian hàng
- Bước 3 dùng object hoàn chỉnh để lưu database
- Sau khi lưu thành công phải xóa session để tránh rác bộ nhớ

### Ưu điểm
- Dữ liệu không bị lộ ra HTML
- Người dùng không thể F12 sửa trực tiếp object trong session
- Code form wizard rõ ràng hơn khi dùng object chung

### Nhược điểm
- Tốn bộ nhớ server vì dữ liệu được giữ trong session
- Nếu nhiều người dùng vào rồi bỏ giữa chừng, session rác có thể làm phình RAM
- Cần dọn session sau khi hoàn tất để tránh tồn đọng bộ nhớ