package iuh.fit.inventoryservice.init;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public void run(String... args) {
        try {
            System.out.println(">>> [INVENTORY] Đang làm sạch và nạp dữ liệu mới lên máy .41...");

            // Danh sách các sản phẩm bạn cần quản lý tồn kho
            String[] stockKeys = {
                    "prod-001", "p1", "prod-002", "prod-003", "prod-004",
                    "prod-005", "prod-006", "prod-007", "prod-008", "prod-009",
                    "prod-010", "prod-011", "prod-012", "prod-013"
            };

            for (String id : stockKeys) {
                // Nạp Key chuẩn có chữ :stock:
                redisTemplate.opsForValue().set("product:stock:" + id, "900");
            }

            System.out.println(">>> THÀNH CÔNG: Đã nạp 900 đơn vị cho 14 mã hàng.");
            System.out.println(">>> Lưu ý: Các Key cũ không có chữ ':stock:' sẽ vẫn tồn tại nhưng không ảnh hưởng đến code của bạn.");

        } catch (Exception e) {
            System.err.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            System.err.println(">>> LỖI KẾT NỐI: Không thể gửi dữ liệu sang máy .41!");
            System.err.println(">>> Lý do: " + e.getMessage());
            System.err.println(">>> Hãy bảo bạn máy .41 TẮT FIREWALL ngay lập tức.");
            System.err.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        }
    }
}