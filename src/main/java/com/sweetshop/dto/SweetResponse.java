package com.sweetshop.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SweetResponse {

    private Long id;
    private String name;
    private String category;
    private double price;
    private int quantity;
}
