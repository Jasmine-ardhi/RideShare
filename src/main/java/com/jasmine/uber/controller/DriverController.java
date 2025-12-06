package com.jasmine.uber.controller;

import com.jasmine.uber.model.Ride;
import com.jasmine.uber.service.RideService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver")
public class DriverController {

    @Autowired
    private RideService rideService;

    @GetMapping("/rides/requests")
    public ResponseEntity<List<Ride>> getRequestedRides() {

        return ResponseEntity.ok(
                rideService.getRequestedRides());
    }

    @PostMapping("/rides/{id}/accept")
    public ResponseEntity<Ride> acceptRide(
            @PathVariable String id,
            Authentication authentication) {

        return ResponseEntity.ok(
                rideService.acceptRide(
                        id,
                        authentication.getName()
                ));
    }
}
