package com.example.dealervehicleapiapplication.repo;

import com.example.dealervehicleapiapplication.model.Vehicle;
import com.example.dealervehicleapiapplication.model.enums.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByDealerId(Long dealerId);
    List<Vehicle> findByDealer_SubscriptionType(SubscriptionType type);
}

