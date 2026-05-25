package com.example.it211ss09hw03.controller;

import com.example.it211ss09hw03.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/inventories")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/update-stock")
    public String updateStock(@RequestParam String productId, @RequestParam int qty) {
        try {
            inventoryService.updateStock(productId, qty);
            return "Đã cập nhật kho cho sản phẩm: " + productId + " với số lượng: " + qty;
        } catch (Exception e) {
            return "Có lỗi xảy ra khi cập nhật kho!";
        }
    }
}
