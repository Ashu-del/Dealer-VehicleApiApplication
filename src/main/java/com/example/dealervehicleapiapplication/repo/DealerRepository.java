package com.example.dealervehicleapiapplication.repo;

import com.example.dealervehicleapiapplication.model.Dealer;
import com.example.dealervehicleapiapplication.model.enums.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DealerRepository extends JpaRepository<Dealer, Long> {
    List<Dealer> findBySubscriptionType(SubscriptionType type);
}
