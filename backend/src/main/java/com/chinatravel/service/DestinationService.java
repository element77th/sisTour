package com.chinatravel.service;

import com.chinatravel.dto.*;
import com.chinatravel.entity.Destination;
import com.chinatravel.entity.Food;
import com.chinatravel.entity.RouteItem;
import com.chinatravel.repository.DestinationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DestinationService {

    private final DestinationRepository destinationRepository;

    public DestinationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    public List<DestinationSummaryDto> listAll() {
        return destinationRepository.findAll().stream()
                .map(this::toSummary)
                .toList();
    }

    @Transactional(readOnly = true)
    public DestinationDetailDto getById(Long id) {
        Destination destination = destinationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Destination not found"));
        destination.getRouteItems().size();
        destination.getFoods().size();
        return toDetail(destination);
    }

    private DestinationSummaryDto toSummary(Destination d) {
        return new DestinationSummaryDto(
                d.getId(), d.getNameZh(), d.getNameEn(), d.getCoverImage(),
                d.getDescZh(), d.getDescEn(), d.getLocationZh(), d.getLocationEn()
        );
    }

    private DestinationDetailDto toDetail(Destination d) {
        List<RouteItemDto> routes = d.getRouteItems().stream()
                .map(this::toRouteDto)
                .toList();
        List<FoodDto> foods = d.getFoods().stream()
                .map(this::toFoodDto)
                .toList();
        return new DestinationDetailDto(
                d.getId(), d.getNameZh(), d.getNameEn(), d.getCoverImage(),
                d.getDescZh(), d.getDescEn(), d.getLocationZh(), d.getLocationEn(),
                routes, foods
        );
    }

    private RouteItemDto toRouteDto(RouteItem r) {
        return new RouteItemDto(
                r.getId(), r.getDay(), r.getSortOrder(),
                r.getNameZh(), r.getNameEn(), r.getDescZh(), r.getDescEn(),
                r.getImage(), r.getDurationZh(), r.getDurationEn()
        );
    }

    private FoodDto toFoodDto(Food f) {
        return new FoodDto(
                f.getId(), f.getNameZh(), f.getNameEn(),
                f.getDescZh(), f.getDescEn(), f.getImage()
        );
    }
}
