package com.swiftdispatch.trackingservice;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TrackingRepository extends JpaRepository<Tracking, Long> {

    List<Tracking> findByShipmentIdOrderByTimestampDesc(Long shipmentId);

    Optional<Tracking> findFirstByShipmentIdOrderByTimestampDesc(Long shipmentId);
}