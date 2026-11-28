package com.swiftdispatch.trackingservice;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tracking")
public class TrackingController {

    private final TrackingRepository repository;

    public TrackingController(TrackingRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Tracking> addLocationUpdate(@Valid @RequestBody Tracking tracking) {
        tracking.setTrackingId(null);
        tracking.setTimestamp(java.time.LocalDateTime.now());
        Tracking saved = repository.save(tracking);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/shipment/{shipmentId}")
    public List<Tracking> getHistory(@PathVariable Long shipmentId) {
        return repository.findByShipmentIdOrderByTimestampDesc(shipmentId);
    }

    @GetMapping("/shipment/{shipmentId}/latest")
    public ResponseEntity<Tracking> getLatest(@PathVariable Long shipmentId) {
        return repository.findFirstByShipmentIdOrderByTimestampDesc(shipmentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}