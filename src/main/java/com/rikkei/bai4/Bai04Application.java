package com.rikkei.bai4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bai04Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai04Application.class, args);
    }

}

// 1. Spring Boot quản lý cấu hình mặc định như thế nào?
//Spring Boot hoạt động theo nguyên lý "Convention over Configuration" (Quy ước thay vì Cấu hình).
//Hệ thống có sẵn một bộ tham số mặc định cực kỳ đồ sộ được định nghĩa bên trong thư viện spring-boot-autoconfigure.
//Khi ứng dụng khởi động, Spring Boot sẽ tự nạp các giá trị này (ví dụ: Port mặc định là 8080, Context path là /).
//Tuy nhiên, Spring Boot cho phép chúng ta ghi đè (Override) các giá trị này một cách dễ dàng thông qua các file cấu hình như application.properties hoặc application.yml mà không cần sửa code.
//2. Có thể tìm danh sách các cấu hình này ở đâu?
// có thể tìm thấy danh sách đầy đủ (thường được gọi là Common Application Properties) tại:
//Tài liệu chính thức: Trang chủ docs.spring.io. Đây là "cuốn từ điển" đầy đủ nhất.
//Trong IDE: Nếu dùng IntelliJ IDEA, khi gõ trong file application.properties, IDE sẽ tự động gợi ý các thuộc tính có sẵn nhờ vào file metadata nằm trong JAR của Spring Boot.