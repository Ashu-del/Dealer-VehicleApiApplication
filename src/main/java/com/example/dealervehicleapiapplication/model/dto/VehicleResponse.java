package com.example.dealervehicleapiapplication.model.dto;
import com.example.dealervehicleapiapplication.model.enums.VehicleStatus;

public class VehicleResponse {
    private Long id;
    private String model;
    private Double price;
    private VehicleStatus status;
    private String dealerName;

    public VehicleResponse(Long id, String model, Double price, VehicleStatus status, String dealerName) {
        this.id = id;
        this.model = model;
        this.price = price;
        this.status = status;
        this.dealerName = dealerName;
    }

    public Long getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public Double getPrice() {
        return price;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public String getDealerName() {
        return dealerName;
    }
}