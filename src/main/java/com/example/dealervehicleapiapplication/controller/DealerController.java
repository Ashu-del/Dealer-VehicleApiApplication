package com.example.dealervehicleapiapplication.controller;


import com.example.dealervehicleapiapplication.model.Dealer;
import com.example.dealervehicleapiapplication.model.dto.DealerRequest;
import com.example.dealervehicleapiapplication.service.DealerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dealers")
@RequiredArgsConstructor
public class DealerController {
    @Autowired
    private  DealerService dealerService;

    @PostMapping()
    public Dealer createDealer(@RequestBody DealerRequest request) {
        return dealerService.createDealer(request);
    }

    @GetMapping("/{id}")
    public Dealer getDealer(@PathVariable Long id) {
        return dealerService.getDealer(id);
    }

    @GetMapping
    public List<Dealer> getAllDealers() {
        return dealerService.getAllDealers();
    }

    @PutMapping("/{id}")
    public Dealer updateDealer(@PathVariable Long id, @RequestBody DealerRequest request) {
        return dealerService.updateDealer(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteDealer(@PathVariable Long id) {
        dealerService.deleteDealer(id);
    }
}
