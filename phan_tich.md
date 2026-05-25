# Phân tích: Vì sao dùng Parameterized {} tối ưu hơn dấu +

- **Tránh cộng chuỗi không cần thiết**  
  Khi dùng dấu `+`, Java sẽ tạo đối tượng String mới ngay cả khi log level không bật. Điều này gây lãng phí CPU và bộ nhớ.

- **Lazy evaluation**  
  Với cú pháp `{}`, SLF4J chỉ thực hiện thay thế tham số khi log level tương ứng được bật. Nếu log level tắt, không có phép nối chuỗi nào xảy ra.

- **Đọc dễ dàng & chuẩn hóa**  
  Cú pháp `{}` giúp log rõ ràng, dễ bảo trì, đồng nhất trong toàn hệ thống, tránh lỗi copy-paste và sai nguồn log.
