package com.example.dealervehicleapiapplication.service;


import com.example.dealervehicleapiapplication.exception.ResourceNotFoundException;
import com.example.dealervehicleapiapplication.model.Dealer;
import com.example.dealervehicleapiapplication.model.dto.DealerRequest;
import com.example.dealervehicleapiapplication.repo.DealerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DealerService {
    @Autowired
    private final DealerRepository dealerRepository;

    public DealerService(@Autowired DealerRepository dealerRepository) {
        this.dealerRepository = dealerRepository;

    }
    public Dealer createDealer(DealerRequest request) {
        Dealer dealer = new Dealer();
        dealer.setName(request.getName());
        dealer.setEmail(request.getEmail());
        dealer.setSubscriptionType(request.getSubscriptionType());
        return dealerRepository.save(dealer);
    }
    public Dealer getDealer(Long id) {
        return dealerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found with id: " + id));
    }

    public List<Dealer> getAllDealers() {
        return dealerRepository.findAll();
    }

    public Dealer updateDealer(Long id, DealerRequest request) {
        Dealer dealer = getDealer(id);
        dealer.setName(request.getName());
        dealer.setEmail(request.getEmail());
        dealer.setSubscriptionType(request.getSubscriptionType());
        return dealerRepository.save(dealer);
    }

    public void deleteDealer(Long id) {
        dealerRepository.delete(getDealer(id));
    }
}
