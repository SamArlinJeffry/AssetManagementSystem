package com.hexaware.AssetManagement.service;

import java.util.List;

import com.hexaware.AssetManagement.model.AssetAllocation;

public interface AssetAllocationService {

    AssetAllocation allocateAsset(AssetAllocation allocation);

    List<AssetAllocation> getAllAllocations();

    AssetAllocation getAllocationById(Long id);

    void returnAsset(Long id);
}