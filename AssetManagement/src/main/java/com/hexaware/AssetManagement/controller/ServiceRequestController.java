package com.hexaware.AssetManagement.controller;

import com.hexaware.AssetManagement.model.ServiceRequest;
import com.hexaware.AssetManagement.service.ServiceRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin("*")
public class ServiceRequestController {

    @Autowired
    private ServiceRequestService service;

    @PostMapping
    public ServiceRequest raiseRequest(@RequestBody ServiceRequest request) {
        return service.raiseRequest(request);
    }

    @GetMapping
    public List<ServiceRequest> getAllRequests() {
        return service.getAllRequests();
    }

    @GetMapping("/{id}")
    public ServiceRequest getRequestById(@PathVariable Long id) {
        return service.getRequestById(id);
    }

    @PutMapping("/{id}")
    public ServiceRequest updateStatus(@PathVariable Long id, @RequestParam String status) {
        return service.updateStatus(id, status);
    }
}