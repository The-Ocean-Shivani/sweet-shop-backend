package com.sweetshop.controller;

import com.sweetshop.dto.SweetResponse;
import com.sweetshop.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sweets")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/{id}/purchase")
    public SweetResponse purchase(@PathVariable Long id) {
        return inventoryService.purchase(id);
    }

    @PostMapping("/{id}/restock")
    public SweetResponse restock(
            @PathVariable Long id,
            @RequestParam int qty) {
        return inventoryService.restock(id, qty);
    }
}
