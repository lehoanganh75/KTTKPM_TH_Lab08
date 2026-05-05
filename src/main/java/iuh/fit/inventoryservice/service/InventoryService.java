package iuh.fit.inventoryservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    @Autowired
    private StringRedisTemplate redisTemplate;

    // Thống nhất với nhóm: Dùng "product:stock:" làm tiền tố trong Redis
    private static final String STOCK_KEY_PREFIX = "product:stock:";

    public Long getStock(String productId) {
        String val = redisTemplate.opsForValue().get(STOCK_KEY_PREFIX + productId);
        return (val != null) ? Long.parseLong(val) : 0L;
    }

    public boolean decreaseStock(String productId, int quantity) {
        String key = STOCK_KEY_PREFIX + productId;

        // Kiểm tra xem sản phẩm có tồn tại trong kho không trước khi trừ
        if (!redisTemplate.hasKey(key)) return false;

        Long remaining = redisTemplate.opsForValue().decrement(key, (long) quantity);

        if (remaining != null && remaining < 0) {
            redisTemplate.opsForValue().increment(key, (long) quantity); // Hoàn tác
            return false;
        }
        return true;
    }
}