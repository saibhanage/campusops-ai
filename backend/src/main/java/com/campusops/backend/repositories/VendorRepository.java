package com.campusops.backend.repositories;

import com.campusops.backend.models.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository gives us free methods like save(), findAll(), findById(), etc.
public interface VendorRepository extends JpaRepository<Vendor, Long> {
}