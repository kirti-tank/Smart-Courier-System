package com.example.Smart.Courier.System.services;

import com.example.Smart.Courier.System.model.DeliveryAssignment;
import com.example.Smart.Courier.System.model.Packages;
import com.example.Smart.Courier.System.model.User;
import com.example.Smart.Courier.System.repository.DeliveryAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DeliveryAssignmentService {
    @Autowired
    private DeliveryAssignmentRepository repository;

    public void assignPackage(Packages pkg, User agent) {
        DeliveryAssignment assignment = new DeliveryAssignment();
        assignment.setAgent(agent);
        assignment.setPackages(pkg);
        assignment.setAssignedTime(LocalDateTime.now());
        assignment.setStatus("ASSIGNED");
        repository.save(assignment);
    }

    public void simulateProgress(DeliveryAssignment assignment) {
        assignment.setStatus("IN_PROGRESS");
        assignment.setUpdatedTime(LocalDateTime.now());
        repository.save(assignment);
    }

}
