Phân tích logic

Nguyên nhân tài khoản user vẫn truy cập được /admin/orders 
là do cấu hình hiện tại chỉ kiểm tra đã đăng nhập hay chưa, chứ không kiểm tra vai trò (role).

Cấu hình hiện tại chỉ cần đã đăng nhập là được truy cập.
Spring Security lúc này không có phần tách rôle
nên tài khoản có role USER hay ADMIN đều giong nhau khi truy cập /admin/orders.
Nguyên nhân: Thiếu phần phân quyền 