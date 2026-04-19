Lựa chọn LocaleResolver: Sử dụng CookieLocaleResolver.

Lý do: Session bị hủy khi đóng trình duyệt hoặc hết timeout, không đáp ứng yêu cầu 
"tắt máy đi ngủ, hôm sau mở lại vẫn còn". CookieLocaleResolver lưu vào ổ cứng trình duyệt nên đảm bảo 
tính bền vững dài hạn.

Lỗi ở Bẫy 1: Lỗi 400 xảy ra vì Spring mặc định coi @CookieValue là bắt buộc (required = true). 
Khi khách lạ chưa có cookie, Spring không tìm thấy và ném ngoại lệ trước khi code kịp xử lý.

--> Thêm thuộc tính required = false (hoặc defaultValue = "giá trị mặc định") vào Annotation 
@CookieValue.


