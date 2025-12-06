package com.jasmine.uber.controller;

import com.jasmine.uber.dto.CreateRideRequest;
import com.jasmine.uber.model.Ride;
import com.jasmine.uber.service.RideService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    @Autowired
    private RideService rideService;

    @PostMapping("/rides")
    public ResponseEntity<Ride> createRide(
            @Valid @RequestBody CreateRideRequest request,
            Authentication authentication) {

        String userId = authentication.getName();
        return ResponseEntity.ok(
                rideService.createRide(request, userId));
    }

    @PostMapping("/rides/{id}/complete")
    public ResponseEntity<Ride> completeRide(
            @PathVariable String id) {

        return ResponseEntity.ok(
                rideService.completeRide(id));
    }

    @GetMapping("/user/rides")
    public ResponseEntity<List<Ride>> getUserRides(
            Authentication authentication) {

        return ResponseEntity.ok(
                rideService.getUserRides(authentication.getName()));
    }
}
