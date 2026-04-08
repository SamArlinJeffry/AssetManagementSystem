package com.hexaware.AssetManagement.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.AssetManagement.model.AssetAllocation;

@Repository
public interface AssetAllocationRepository extends JpaRepository<AssetAllocation, Long> {
}