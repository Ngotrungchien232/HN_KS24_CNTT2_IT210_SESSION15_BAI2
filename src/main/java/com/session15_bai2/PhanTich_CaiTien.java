package com.session15_bai2;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.*;

//Phần 1 - Phân tích logic
//Lý do câu lệnh UPDATE không có tác dụng là vì Spring Data JPA mặc định coi các câu lệnh @Query
//là truy vấn đọc dữ liệu (SELECT - Read-only).
//
//Để thực thi các lệnh làm thay đổi dữ liệu (DML như INSERT, UPDATE, DELETE), bạn thiếu 2 annotation cốt lõi:
//
//@Modifying: Báo cho Spring Data JPA biết đây là lệnh thay đổi dữ liệu, không phải lệnh lấy dữ liệu.
//
//@Transactional: Mọi thao tác thay đổi dữ liệu trong database đều yêu cầu phải nằm trong một Transaction để đảm bảo tính toàn vẹn (ACID).
//Nếu không có, thao tác sẽ bị từ chối hoặc tự động rollback.

public class PhanTich_CaiTien {
    // sửa lại code theo yêu cầu của đề bài

}

//@Repository
//public interface OrderRepository extends JpaRepository<Order, Long> {
//
//    @Transactional
//    @Modifying
//    @Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId AND o.status != 'DELIVERED'")
//    int cancelFraudulentOrder(@Param("orderId") Long orderId);
//}


// 3. ĐỀ XUẤT THÊM CÁCH XỬ LÝ
//Đề xuất xử lý bẫy dữ liệu (Edge case)
//
//1) Trường hợp orderId là số âm
//Không nên để logic này đi xuống Database. Cần chặn ngay từ tầng Controller hoặc Service:
//        - Ở Controller: dùng annotation @Positive (thuộc gói spring-boot-starter-validation) cho tham số đầu vào.
//- Ở Service: kiểm tra if (orderId <= 0) và ném Exception, ví dụ:
//        throw new IllegalArgumentException("ID không hợp lệ");
//
//2) Trường hợp đơn hàng đã ở trạng thái DELIVERED
//Cách tối ưu ở tầng Database là chặn trực tiếp trong JPQL:
//AND o.status != 'DELIVERED'
//
//Ở tầng Service, gọi:
//int updatedRows = orderRepository.cancelFraudulentOrder(orderId);
//
//Nếu updatedRows == 0, trả về thông báo cho Admin:
//        "Hủy thất bại. Đơn hàng không tồn tại hoặc đã được giao thành công!"
