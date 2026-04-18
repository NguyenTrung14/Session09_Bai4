# Phần 2 - So sánh & Lựa chọn

## Bảng so sánh 2 giải pháp

| Tiêu chí | Giải pháp 1: input hidden | Giải pháp 2: @SessionAttributes |
|---------|----------------------------|----------------------------------|
| Khả năng bảo mật | Thấp hơn, vì dữ liệu nằm trong HTML, người dùng có thể F12 sửa | Cao hơn, vì dữ liệu nằm ở server session |
| Khách có thể sửa dữ liệu không? | Có, rất dễ sửa hidden input | Không sửa trực tiếp được session trên server |
| Độ phức tạp khi code | Đơn giản lúc đầu, nhưng form nhiều trường sẽ rất rối | Code phức tạp hơn chút nhưng sạch và dễ quản lý hơn |
| Rủi ro phình bộ nhớ server | Thấp, gần như không giữ dữ liệu trên server | Cao hơn, vì phải giữ object trong session |
| Phù hợp với form nhiều bước, nhiều trường | Kém phù hợp nếu dữ liệu lớn | Phù hợp hơn |

## Kết luận lựa chọn

Giải pháp an toàn nhất là dùng **@SessionAttributes** vì dữ liệu được giữ ở phía server, hạn chế việc người dùng F12 chỉnh sửa dữ liệu trong form.

Tuy nhiên, vì dữ liệu session chiếm RAM server nên bắt buộc phải dọn dẹp session sau khi lưu DB thành công ở Bước 3 bằng cách gọi:

status.setComplete();

Như vậy hệ thống vừa an toàn hơn, vừa tránh được bẫy tràn RAM do session rác tồn đọng.