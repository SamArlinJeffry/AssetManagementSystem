package com.hexaware.AssetManagement.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.AssetManagement.model.AssetAllocation;
import com.hexaware.AssetManagement.repository.AssetAllocationRepository;

@Service
public class AssetAllocationServiceImpl implements AssetAllocationService {

    @Autowired
    private AssetAllocationRepository repo;

    @Override
    public AssetAllocation allocateAsset(AssetAllocation allocation) {
        return repo.save(allocation);
    }

    @Override
    public List<AssetAllocation> getAllAllocations() {
        return repo.findAll();
    }

    @Override
    public AssetAllocation getAllocationById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void returnAsset(Long id) {
        repo.deleteById(id);
    }
}