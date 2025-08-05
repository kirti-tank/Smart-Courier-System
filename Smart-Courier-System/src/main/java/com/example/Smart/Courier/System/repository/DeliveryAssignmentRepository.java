package com.example.Smart.Courier.System.repository;

import com.example.Smart.Courier.System.model.DeliveryAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryAssignmentRepository extends JpaRepository<DeliveryAssignment , Long> {
    List<DeliveryAssignment> findByStatus(String status);
}
