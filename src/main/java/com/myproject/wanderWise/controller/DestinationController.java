package com.myproject.wanderWise.controller;
import com.myproject.wanderWise.service.DestinationService;
import com.myproject.wanderWise.dto.DestinationRequest;
import com.myproject.wanderWise.dto.DestinationResponse;
import com.myproject.wanderWise.entity.Destination;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/destinations")
public class DestinationController {
    private final DestinationService destinationService;

    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    @GetMapping
    public List<DestinationResponse> getAllDestinations() {
        return destinationService.getAllDestinations();
    }


    @GetMapping("/{id}")
    public DestinationResponse getDestinationById(@PathVariable Long id) {
        return destinationService.getDestinationById(id);
    }

    @GetMapping(params = "country")
    public List<DestinationResponse> getDestinationsByCountry(@RequestParam String country) {
        return destinationService.getDestinationsByCountry(country);
    }

    @PostMapping
    public Destination createDestination(@Valid @RequestBody DestinationRequest request){
        return destinationService.createDestination(request);
    }

    @PutMapping("/{id}")
    public DestinationResponse updateDestination(@PathVariable Long id, @Valid @RequestBody DestinationRequest request) {   
        return destinationService.updateDestination(id, request);
    }


    @DeleteMapping("/{id}")
    public void deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
    }   

    @PatchMapping("/{id}")
    public DestinationResponse patchDestination(
        @PathVariable Long id,
        @RequestBody Map<String, Object> updates) {
            return destinationService.patchDestination(id, updates);
        }
}
