package com.campusops.backend.controllers;

import com.campusops.backend.models.Vendor;
import com.campusops.backend.repositories.VendorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendors") // All URLs in this class will start with /api/vendors
public class VendorController {

    private final VendorRepository vendorRepository;

    // Injecting the repository so we can talk to the database
    public VendorController(VendorRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }

    // 1. GET Request: Fetch all vendors
    @GetMapping
    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    // 2. POST Request: Add a new vendor
    @PostMapping
    public Vendor createVendor(@RequestBody Vendor vendor) {
        return vendorRepository.save(vendor); // Saves to Supabase and returns the saved object
    }
}