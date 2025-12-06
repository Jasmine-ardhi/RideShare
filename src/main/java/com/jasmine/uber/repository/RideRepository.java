package com.jasmine.uber.repository;

import com.jasmine.uber.model.Ride;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface RideRepository extends MongoRepository<Ride, String> {

    List<Ride> findByStatus(String status);

    List<Ride> findByDriverId(String driverId);

    List<Ride> findByUserId(String userId);
}
