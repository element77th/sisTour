package com.chinatravel.dto;

public record RouteItemDto(
        Long id,
        Integer day,
        Integer sortOrder,
        String nameZh,
        String nameEn,
        String descZh,
        String descEn,
        String image,
        String durationZh,
        String durationEn
) {}
