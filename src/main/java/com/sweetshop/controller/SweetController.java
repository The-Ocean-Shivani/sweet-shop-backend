package com.sweetshop.controller;

import com.sweetshop.dto.SweetRequest;
import com.sweetshop.dto.SweetResponse;
import com.sweetshop.service.SweetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sweets")
@RequiredArgsConstructor
public class SweetController {

    private final SweetService sweetService;

    @PostMapping
    public SweetResponse addSweet(@Valid @RequestBody SweetRequest request) {
        return sweetService.addSweet(request);
    }

    @GetMapping
    public List<SweetResponse> getAll() {
        return sweetService.getAllSweets();
    }

    @GetMapping("/search/name")
    public List<SweetResponse> searchByName(@RequestParam String value) {
        return sweetService.searchByName(value);
    }

    @GetMapping("/search/category")
    public List<SweetResponse> searchByCategory(@RequestParam String value) {
        return sweetService.searchByCategory(value);
    }

    @GetMapping("/search/price")
    public List<SweetResponse> searchByPrice(
            @RequestParam double min,
            @RequestParam double max) {
        return sweetService.searchByPrice(min, max);
    }

    @PutMapping("/{id}")
    public SweetResponse update(
            @PathVariable Long id,
            @Valid @RequestBody SweetRequest request) {
        return sweetService.updateSweet(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        sweetService.deleteSweet(id);
    }
}
