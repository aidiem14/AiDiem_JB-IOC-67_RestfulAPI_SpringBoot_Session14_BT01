package springboot.milkteamanagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class TestController {
    @GetMapping
    public String getOrders() {
        return "Truy cập thành công hệ thống dữ liệu đơn hàng quán Trà Sữa!";
    }
}
