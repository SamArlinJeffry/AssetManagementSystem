package com.hexaware.AssetManagement.service;

import java.util.List;

import com.hexaware.AssetManagement.model.ServiceRequest;

public interface ServiceRequestService {

    ServiceRequest raiseRequest(ServiceRequest request);

    List<ServiceRequest> getAllRequests();

    ServiceRequest getRequestById(Long id);

    ServiceRequest updateStatus(Long id, String status);
}