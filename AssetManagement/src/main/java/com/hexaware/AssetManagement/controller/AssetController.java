package com.hexaware.AssetManagement.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.AssetManagement.model.Asset;
import com.hexaware.AssetManagement.service.AssetService;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin("*")
public class AssetController {

    @Autowired
    private AssetService service;

    @PostMapping
    public Asset addAsset(@RequestBody Asset asset) {
        return service.addAsset(asset);
    }

    @GetMapping
    public List<Asset> getAllAssets() {
        return service.getAllAssets();
    }

    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return service.getAssetById(id);
    }

    @PutMapping("/{id}")
    public Asset updateAsset(@PathVariable Long id, @RequestBody Asset asset) {
        return service.updateAsset(id, asset);
    }

    @DeleteMapping("/{id}")
    public String deleteAsset(@PathVariable Long id) {
        service.deleteAsset(id);
        return "Asset deleted successfully";
    }
}