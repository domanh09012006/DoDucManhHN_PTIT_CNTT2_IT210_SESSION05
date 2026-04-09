Luồng dữ liệu (Step-by-step):
View A (Danh sách): Người dùng bấm vào link "Sửa" có kèm ID (Ví dụ: /bai3/edit/1).

Controller: Nhận ID từ đường dẫn (@PathVariable).

Service: Controller hỏi Service: "Ông có món ăn nào ID là 1 không?".

Trường hợp 1 (Có): Service trả về đối tượng Dish. Controller bỏ nó vào Model (với tên là dish) rồi mở trang edit-dish.html.

Trường hợp 2 (Không): Controller không tìm thấy món ăn, tạo một thông báo lỗi và đuổi người dùng về lại trang danh sách.

View B (Trang sửa): Thymeleaf dùng th:object để "hứng" đối tượng dish và dùng th:field để tự động điền tên, giá vào các ô Input.