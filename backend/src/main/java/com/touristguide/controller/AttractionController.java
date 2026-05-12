package com.touristguide.controller;

import com.touristguide.model.Attraction;
import com.touristguide.model.Destination;
import com.touristguide.service.AttractionService;
import com.touristguide.service.DestinationService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attractions")
public class AttractionController {

    @Autowired
    private AttractionService attractionService;

    @Autowired
    private DestinationService destinationService;

    @GetMapping
    public ResponseEntity<List<Attraction>> getAllAttractions() {

        List<Attraction> attractions =
                attractionService.getAllAttractions();

        return ResponseEntity.ok(attractions);
    }

    @GetMapping("/destination/{destinationId}")
    public ResponseEntity<List<Attraction>> getAttractionsByDestination(
            @PathVariable Integer destinationId) {

        Destination destination =
                destinationService.getDestinationById(destinationId);

        if (destination == null) {
            return ResponseEntity.notFound().build();
        }

        List<Attraction> attractions =
                attractionService.getAttractionsByDestination(destination);

        return ResponseEntity.ok(attractions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Attraction> getAttractionDetail(
            @PathVariable Integer id) {

        Attraction attraction =
                attractionService.getAttractionById(id);

        if (attraction == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(attraction);
    }

    @GetMapping("/free")
    public ResponseEntity<List<Attraction>> getFreeAttractions() {

        List<Attraction> attractions =
                attractionService.getFreeAttractions();

        return ResponseEntity.ok(attractions);
    }
}