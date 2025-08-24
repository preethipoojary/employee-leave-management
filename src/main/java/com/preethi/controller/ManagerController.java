package com.preethi.controller;

import com.preethi.model.Manager;
import com.preethi.repository.ManagerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/managers")
public class ManagerController {

    @Autowired
    private ManagerRepository managerRepository;

    // Get all managers
    @GetMapping
    public List<Manager> getAllManagers() {
        return managerRepository.findAll();
    }

    // Get manager by ID
    @GetMapping("/{id}")
    public Manager getManagerById(@PathVariable int id) {
        return managerRepository.findById(id).orElse(null);
    }

    // Add a new manager
    @PostMapping
    public Manager addManager(@RequestBody Manager manager) {
        return managerRepository.save(manager);
    }

    // Update manager details
    @PutMapping("/{id}")
    public Manager updateManager(@PathVariable int id, @RequestBody Manager managerDetails) {
        return managerRepository.findById(id).map(mgr -> {
            mgr.setName(managerDetails.getName());
            mgr.setDepartment(managerDetails.getDepartment());
            return managerRepository.save(mgr);
        }).orElse(null);
    }

    // Delete manager by ID
    @DeleteMapping("/{id}")
    public void deleteManager(@PathVariable int id) {
        managerRepository.deleteById(id);
    }
}
