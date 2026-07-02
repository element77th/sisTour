package com.chinatravel.controller;

import com.chinatravel.dto.DestinationDetailDto;
import com.chinatravel.dto.DestinationSummaryDto;
import com.chinatravel.service.DestinationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    private final DestinationService destinationService;

    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    @GetMapping
    public List<DestinationSummaryDto> list() {
        return destinationService.listAll();
    }

    @GetMapping("/{id}")
    public DestinationDetailDto detail(@PathVariable Long id) {
        return destinationService.getById(id);
    }
}
