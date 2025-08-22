package com.example.dealervehicleapiapplication.service;

import com.example.dealervehicleapiapplication.exception.ResourceNotFoundException;
import com.example.dealervehicleapiapplication.model.Dealer;
import com.example.dealervehicleapiapplication.model.Vehicle;
import com.example.dealervehicleapiapplication.model.dto.VehicleRequest;
import com.example.dealervehicleapiapplication.model.dto.VehicleResponse;
import com.example.dealervehicleapiapplication.model.enums.SubscriptionType;
import com.example.dealervehicleapiapplication.repo.DealerRepository;
import com.example.dealervehicleapiapplication.repo.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehicleService {
    @Autowired
    private final VehicleRepository vehicleRepository;
    @Autowired
    private final DealerRepository dealerRepository;

    public VehicleService(VehicleRepository vehicleRepository, DealerRepository dealerRepository) {
        this.vehicleRepository = vehicleRepository;
        this.dealerRepository = dealerRepository;
    }

    public VehicleResponse createVehicle(VehicleRequest request) {
        Dealer dealer = dealerRepository.findById(request.getDealerId())
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

        Vehicle vehicle = new Vehicle();
        vehicle.setDealer(dealer);
        vehicle.setId(request.getDealerId());
        vehicle.setModel(request.getModel());
        vehicle.setPrice(request.getPrice());
        vehicle.setStatus(request.getStatus());

        Vehicle saved = vehicleRepository.save(vehicle);

        return mapToResponse(saved);
    }

    public VehicleResponse getVehicle(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));
        return mapToResponse(vehicle);
    }

    public List<VehicleResponse> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public VehicleResponse updateVehicle(Long id, VehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));

        Dealer dealer = dealerRepository.findById(request.getDealerId())
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

        vehicle.setDealer(dealer);
        vehicle.setModel(request.getModel());
        vehicle.setPrice(request.getPrice());
        vehicle.setStatus(request.getStatus());

        Vehicle updated = vehicleRepository.save(vehicle);

        return mapToResponse(updated);
    }

    public void deleteVehicle(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));
        vehicleRepository.delete(vehicle);
    }

    public List<VehicleResponse> getVehiclesByPremiumDealers() {
        return vehicleRepository.findByDealer_SubscriptionType(SubscriptionType.PREMIUM)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private VehicleResponse mapToResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getModel(),
                vehicle.getPrice(),
                vehicle.getStatus(),
                vehicle.getDealer().getName()
        );
    }
}
