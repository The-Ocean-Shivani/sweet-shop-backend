package com.sweetshop.service;

import com.sweetshop.entity.Sweet;
import com.sweetshop.repository.SweetRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private SweetRepository sweetRepository;

    @InjectMocks
    private InventoryService inventoryService;

    @Test
    void shouldDecreaseQuantityWhenPurchased() {
        Sweet sweet = Sweet.builder()
                .id(1L)
                .name("Jalebi")
                .quantity(2)
                .build();

        when(sweetRepository.findById(1L))
                .thenReturn(Optional.of(sweet));

        var response = inventoryService.purchase(1L);

        assertEquals(1, response.getQuantity());
    }

    @Test
    void shouldThrowExceptionWhenOutOfStock() {
        Sweet sweet = Sweet.builder()
                .id(1L)
                .quantity(0)
                .build();

        when(sweetRepository.findById(1L))
                .thenReturn(Optional.of(sweet));

        assertThrows(RuntimeException.class,
                () -> inventoryService.purchase(1L));
    }
}
