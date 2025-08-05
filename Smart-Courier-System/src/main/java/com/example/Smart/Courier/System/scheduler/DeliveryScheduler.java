package com.example.Smart.Courier.System.scheduler;

import com.example.Smart.Courier.System.model.DeliveryAssignment;
import com.example.Smart.Courier.System.repository.DeliveryAssignmentRepository;
import com.example.Smart.Courier.System.services.DeliveryAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DeliveryScheduler {
    @Autowired
    private DeliveryAssignmentRepository repository;
    @Autowired private DeliveryAssignmentService assignmentService;

    @Scheduled(fixedRate = 300000) // every 5 minutes
    public void updateDeliveryStatus() {
        List<DeliveryAssignment> assigned = repository.findByStatus("ASSIGNED");
        assigned.parallelStream().forEach(assignmentService::simulateProgress);
    }
}
