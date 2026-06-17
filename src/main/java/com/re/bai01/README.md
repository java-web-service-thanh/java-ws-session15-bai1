# [Bài tập 1] Lời Giải Chi Tiết: Phân Quyền Quản Lý Đơn Hàng (SmartRetail Hub)

---

## 📌 Phần 1 - Phân tích logic & Nguyên nhân gốc rễ

### 1. Hiện tượng lỗ hổng bảo mật
Trong cấu hình ban đầu, hệ thống gặp một lỗi nghiêm trọng: Tài khoản có vai trò `USER` (nhân viên thường) sau khi đăng nhập thành công vẫn có toàn quyền truy cập vào đường dẫn quản trị nhạy cảm ` /admin/orders`.

### 2. Nguyên nhân gốc rễ
Dựa trên đoạn mã cấu hình `SecurityFilterChain` hiện tại:
```java
.authorizeHttpRequests(authorize -> authorize
    .requestMatchers("/").permitAll() // Quy tắc 1
    .anyRequest().authenticated()     // Quy tắc 2
)