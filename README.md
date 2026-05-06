# Bài 2 - Trải nghiệm tồi tệ ở lần truy cập đầu tiên

## Phân tích logic

`@CookieValue("guest_name")` mặc định có `required = true`.
Khi khách truy cập lần đầu chưa có cookie `guest_name`, Spring MVC ném `MissingRequestCookieException` ngay ở bước bind tham số.

Vì controller method chưa được gọi, đoạn `if (guestName == null)` trong thân hàm hoàn toàn vô dụng trong trường hợp khách mới.

## Cách sửa

Khai báo giá trị mặc định ngay tại tham số:

```java
@CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName
```

Như vậy Spring MVC không ném lỗi 400 nữa, và `guestName` tự động nhận giá trị `"Khách lạ"` nếu trình duyệt chưa có cookie.

## Cách chạy

Đây là project Spring MVC thuần dạng WAR, không dùng Spring Boot.

```powershell
.\gradlew.bat build
```

Deploy file WAR trong `build/libs` lên Tomcat 10 trở lên.
