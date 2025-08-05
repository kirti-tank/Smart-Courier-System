package com.example.Smart.Courier.System.controller;

import com.example.Smart.Courier.System.model.Packages;
import com.example.Smart.Courier.System.model.User;
import com.example.Smart.Courier.System.repository.PackagesRepository;
import com.example.Smart.Courier.System.repository.UserRepository;
import com.example.Smart.Courier.System.services.DeliveryAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/assignments")
public class AssignmentController {
    @Autowired
    private DeliveryAssignmentService assignmentService;
    @Autowired private PackagesRepository packagesRepository;
    @Autowired private UserRepository userRepository;

    @PostMapping("/assign")
    public String assignPackage(@RequestParam Long packageId, @RequestParam Long agentId) {
        Packages pkg = packagesRepository.findById(packageId).orElseThrow();
        User agent = userRepository.findById(agentId).orElseThrow();
        assignmentService.assignPackage(pkg, agent);
        return "Package assigned successfully.";
    }
}
