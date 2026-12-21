# Ứng dụng quản lý shop thời trang – Java Swing

Ứng dụng desktop quản lý cửa hàng thời trang, làm theo nhóm 3 thành viên.

## Công nghệ

Java 17, Java Swing, JDBC, SQL Server, Maven, Apache POI

## Chức năng

- Quản lý sản phẩm, khách hàng, nhân viên, hóa đơn
- Tìm kiếm, thống kê, xuất báo cáo Excel
- Gửi email, quên mật khẩu qua mã xác nhận

## Cấu trúc

- `src/main/java/store/app/ui` – màn hình Swing
- `src/main/java/store/app/dao` – truy vấn dữ liệu
- `src/main/java/store/app/entity` – đối tượng nghiệp vụ
- `src/main/java/store/app/utils` – kết nối, cấu hình, tiện ích
- `csdl/QuanLyBanHang.sql` – script tạo cơ sở dữ liệu và dữ liệu mẫu

## Chạy dự án

1. Cài JDK 17 và SQL Server, chạy script `csdl/QuanLyBanHang.sql`.
2. Đặt các biến môi trường theo `.env.example` trong cấu hình chạy của IDE. Ứng dụng không tự đọc file `.env`.
3. Mở dự án Maven trong IDE và chạy lớp `store.app.ui.Login_Dialog`.

## Hạn chế đã biết

- Mật khẩu nhân viên còn lưu dạng chữ thường trong cơ sở dữ liệu.
