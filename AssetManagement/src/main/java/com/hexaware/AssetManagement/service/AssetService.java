package com.hexaware.AssetManagement.service;


import java.util.List;

import com.hexaware.AssetManagement.model.Asset;

public interface AssetService {

    Asset addAsset(Asset asset);

    List<Asset> getAllAssets();

    Asset getAssetById(Long id);

    Asset updateAsset(Long id, Asset asset);

    void deleteAsset(Long id);
}