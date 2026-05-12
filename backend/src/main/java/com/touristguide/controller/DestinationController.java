    package com.touristguide.controller;

    import com.touristguide.model.Attraction;
    import com.touristguide.model.Destination;
    import com.touristguide.service.AttractionService;
    import com.touristguide.service.DestinationService;
    import com.touristguide.service.HotelSearchService;
    import com.touristguide.service.HotelService;

    import java.util.HashMap;
    import java.util.List;
    import java.util.Map;

    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/destinations")
    public class DestinationController {

        @Autowired
        private DestinationService destinationService;

        @Autowired
        private AttractionService attractionService;

        @Autowired
        private HotelService hotelService;

        @Autowired
        private HotelSearchService hotelSearchService;

        @GetMapping
        public ResponseEntity<List<Destination>> listDestinations() {

            List<Destination> destinations =
                    destinationService.getAllDestinations();

            return ResponseEntity.ok(destinations);
        }

        @GetMapping("/search")
        public ResponseEntity<List<Destination>> searchDestinations(
                @RequestParam(required = false) String keyword) {

            List<Destination> destinations;

            if (keyword != null && !keyword.trim().isEmpty()) {

                destinations =
                        destinationService.searchDestinations(keyword);

            } else {

                destinations =
                        destinationService.getAllDestinations();
            }

            return ResponseEntity.ok(destinations);
        }

        @GetMapping("/{id}")
        public ResponseEntity<?> getDestinationDetail(
                @PathVariable Integer id) {

            Destination destination =
                    destinationService.getDestinationById(id);

            if (destination == null) {
                return ResponseEntity.notFound().build();
            }

            List<Attraction> attractions =
                    attractionService.getAttractionsByDestination(destination);

            String cityName = destination.getDestinationName();

            List<Map<String, Object>> realHotels =
                    hotelSearchService.searchHotels(cityName);

            Map<String, Object> response = new HashMap<>();

            response.put("destination", destination);
            response.put("attractions", attractions);
            response.put("realHotels", realHotels);
            response.put("attractionCount", attractions.size());
            response.put("hotelCount", realHotels.size());

            return ResponseEntity.ok(response);
        }

        @GetMapping("/test/{id}")
        public ResponseEntity<?> testDestination(
                @PathVariable Integer id) {

            Destination destination =
                    destinationService.getDestinationById(id);

            if (destination == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(destination);
        }

        @GetMapping("/map")
        public ResponseEntity<List<Destination>> showMap() {

            List<Destination> destinations =
                    destinationService.getAllDestinations();

            return ResponseEntity.ok(destinations);
        }
    }