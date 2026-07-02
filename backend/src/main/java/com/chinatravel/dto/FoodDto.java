package com.chinatravel.dto;

public record FoodDto(
        Long id,
        String nameZh,
        String nameEn,
        String descZh,
        String descEn,
        String image
) {}
