package com.sweetshop.service;

import com.sweetshop.dto.SweetRequest;
import com.sweetshop.dto.SweetResponse;
import com.sweetshop.entity.Sweet;
import com.sweetshop.repository.SweetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SweetService {

    private final SweetRepository sweetRepository;

    public SweetResponse addSweet(SweetRequest request) {

        Sweet sweet = Sweet.builder()
                .name(request.getName())
                .category(request.getCategory())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .build();

        Sweet saved = sweetRepository.save(sweet);
        return mapToResponse(saved);
    }

    public List<SweetResponse> getAllSweets() {
        return sweetRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<SweetResponse> searchByName(String name) {
        return sweetRepository.findByNameContainingIgnoreCase(name)
                .stream().map(this::mapToResponse).toList();
    }

    public List<SweetResponse> searchByCategory(String category) {
        return sweetRepository.findByCategoryIgnoreCase(category)
                .stream().map(this::mapToResponse).toList();
    }

    public List<SweetResponse> searchByPrice(double min, double max) {
        return sweetRepository.findByPriceBetween(min, max)
                .stream().map(this::mapToResponse).toList();
    }

    public SweetResponse updateSweet(Long id, SweetRequest request) {

        Sweet sweet = sweetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sweet not found"));

        sweet.setName(request.getName());
        sweet.setCategory(request.getCategory());
        sweet.setPrice(request.getPrice());
        sweet.setQuantity(request.getQuantity());

        return mapToResponse(sweetRepository.save(sweet));
    }

    public void deleteSweet(Long id) {
        sweetRepository.deleteById(id);
    }

    private SweetResponse mapToResponse(Sweet sweet) {
        return SweetResponse.builder()
                .id(sweet.getId())
                .name(sweet.getName())
                .category(sweet.getCategory())
                .price(sweet.getPrice())
                .quantity(sweet.getQuantity())
                .build();
    }
}

