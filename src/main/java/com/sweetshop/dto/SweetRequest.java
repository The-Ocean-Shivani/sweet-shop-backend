package com.sweetshop.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SweetRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String category;

    @Positive
    private double price;

    @Min(0)
    private int quantity;
}
