package com.chinatravel.dto;

import java.util.List;

public record DestinationDetailDto(
        Long id,
        String nameZh,
        String nameEn,
        String coverImage,
        String descZh,
        String descEn,
        String locationZh,
        String locationEn,
        List<RouteItemDto> routeItems,
        List<FoodDto> foods
) {}
