package com.hexaware.AssetManagement.controller;

import com.hexaware.AssetManagement.model.AssetAllocation;
import com.hexaware.AssetManagement.service.AssetAllocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/allocations")
@CrossOrigin("*")
public class AssetAllocationController {

    @Autowired
    private AssetAllocationService service;

    @PostMapping
    public AssetAllocation allocateAsset(@RequestBody AssetAllocation allocation) {
        return service.allocateAsset(allocation);
    }

    @GetMapping
    public List<AssetAllocation> getAllAllocations() {
        return service.getAllAllocations();
    }

    @GetMapping("/{id}")
    public AssetAllocation getAllocationById(@PathVariable Long id) {
        return service.getAllocationById(id);
    }

    @DeleteMapping("/{id}")
    public String returnAsset(@PathVariable Long id) {
        service.returnAsset(id);
        return "Asset returned successfully";
    }
}