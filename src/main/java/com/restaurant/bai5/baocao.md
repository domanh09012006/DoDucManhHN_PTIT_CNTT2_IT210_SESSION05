Kiến trúc 3 tầng (Data Flow)
OrderController: Chỉ làm nhiệm vụ điều hướng, tiếp nhận yêu cầu từ URL /bai5/... và gọi Service.

OrderService: "Bộ não" của hệ thống. Tính toán tổng tiền, thuế VAT, phí dịch vụ tại đây. View chỉ việc hiển thị kết quả.

OrderRepository: Giả lập Database (In-memory). Chứa danh sách các món ăn có sẵn.

Cơ chế bảo mật của ViewResolver
Tại sao người dùng không thể gõ localhost:8080/WEB-INF/templates/hello.html để xem trộm file?

Nguyên tắc: Thư mục /WEB-INF/ là thư mục Private của ứng dụng Java Web. Trình duyệt không có quyền truy cập trực tiếp
vào đây.

Vai trò ViewResolver: Chỉ có InternalResourceViewResolver (của Spring) mới có quyền "vào" thư mục này để lấy file ra
render và gửi về cho người dùng. Đây là "lớp giáp" bảo vệ mã nguồn giao diện của ông.