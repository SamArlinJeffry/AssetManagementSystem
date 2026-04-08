package com.hexaware.AssetManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.AssetManagement.model.Asset;

public interface AssetRepository extends JpaRepository<Asset, Long> {
}