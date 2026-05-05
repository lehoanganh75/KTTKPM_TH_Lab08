package iuh.fit.inventoryservice.controller;

import iuh.fit.inventoryservice.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stock")
@CrossOrigin(origins = "*") // Cho phép Frontend gọi vào lấy stock
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/{productId}")
    public ResponseEntity<?> getStock(@PathVariable String productId) {
        return ResponseEntity.ok(inventoryService.getStock(productId));
    }

    @PostMapping("/decrease/{productId}")
    public ResponseEntity<?> decrease(@PathVariable String productId, @RequestParam int quantity) {
        boolean success = inventoryService.decreaseStock(productId, quantity);
        if (success) {
            return ResponseEntity.ok("Success");
        }
        // Trả về 409 (Conflict) giống như file Postman của Người 4 mong đợi
        return ResponseEntity.status(409).body("Insufficient stock");
    }
}