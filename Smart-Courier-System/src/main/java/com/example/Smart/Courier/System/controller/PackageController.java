package com.example.Smart.Courier.System.controller;


import com.example.Smart.Courier.System.model.Order;
import com.example.Smart.Courier.System.model.Packages;
import com.example.Smart.Courier.System.repository.OrderRepository;
import com.example.Smart.Courier.System.repository.PackagesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/packages")
public class PackageController {
    @Autowired
    private PackagesRepository packagesRepository;
    @Autowired private OrderRepository orderRepository;

    @PostMapping("/add")
    public Packages addPackage(
            @RequestParam Long orderId,
            @RequestParam String sourceLocation,
            @RequestParam String destinationLocation,
            @RequestParam double weight
    ) {
        Order order = orderRepository.findById(orderId).orElseThrow();
        Packages pkg = new Packages(order, sourceLocation, destinationLocation, weight, "PENDING");
        return packagesRepository.save(pkg);
    }

    @PutMapping("/{id}/status")
    public Packages updateStatus(@PathVariable Long id, @RequestBody String status) {
        Packages pkg = packagesRepository.findById(id).orElseThrow();
        pkg.setStatus(status);
        return packagesRepository.save(pkg);
    }
}
