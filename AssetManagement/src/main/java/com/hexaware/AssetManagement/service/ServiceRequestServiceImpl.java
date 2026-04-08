package com.hexaware.AssetManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.AssetManagement.model.ServiceRequest;
import com.hexaware.AssetManagement.repository.ServiceRequestRepository;

@Service
public class ServiceRequestServiceImpl implements ServiceRequestService {

    @Autowired
    private ServiceRequestRepository repo;

    @Override
    public ServiceRequest raiseRequest(ServiceRequest request) {
        return repo.save(request);
    }

    @Override
    public List<ServiceRequest> getAllRequests() {
        return repo.findAll();
    }

    @Override
    public ServiceRequest getRequestById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public ServiceRequest updateStatus(Long id, String status) {
        ServiceRequest req = repo.findById(id).orElse(null);
        if (req != null) {
            req.setStatus(status);
            return repo.save(req);
        }
        return null;
    }
}