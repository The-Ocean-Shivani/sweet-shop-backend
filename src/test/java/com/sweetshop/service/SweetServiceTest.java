package com.sweetshop.service;

import com.sweetshop.dto.SweetRequest;
import com.sweetshop.entity.Sweet;
import com.sweetshop.repository.SweetRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class SweetServiceTest {

    @Mock
    private SweetRepository sweetRepository;

    @InjectMocks
    private SweetService sweetService;

    @Test
    void shouldAddSweetSuccessfully() {
        // GIVEN
        SweetRequest request = new SweetRequest();
        request.setName("Ladoo");
        request.setCategory("Indian");
        request.setPrice(10);
        request.setQuantity(5);

        Sweet savedSweet = Sweet.builder()
                .id(1L)
                .name("Ladoo")
                .category("Indian")
                .price(10)
                .quantity(5)
                .build();

        when(sweetRepository.save(any(Sweet.class))).thenReturn(savedSweet);

        // WHEN
        var response = sweetService.addSweet(request);

        // THEN
        assertEquals("Ladoo", response.getName());
        assertEquals(5, response.getQuantity());
        verify(sweetRepository, times(1)).save(any());
    }

    @Test
    void shouldReturnAllSweets() {
        when(sweetRepository.findAll()).thenReturn(
                List.of(Sweet.builder().id(1L).name("Barfi").build())
        );

        var result = sweetService.getAllSweets();
        assertEquals(1, result.size());
    }
}
