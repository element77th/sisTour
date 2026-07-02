package com.chinatravel.dto;

public record DestinationSummaryDto(
        Long id,
        String nameZh,
        String nameEn,
        String coverImage,
        String descZh,
        String descEn,
        String locationZh,
        String locationEn
) {}
