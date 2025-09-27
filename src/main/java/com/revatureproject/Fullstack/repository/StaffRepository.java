package com.revatureproject.Fullstack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revatureproject.Fullstack.model.Staff;

public interface StaffRepository extends JpaRepository<Staff, Long> {

	  // Find staff by role (e.g., "Hair Stylist", "Receptionist")
    List<Staff> findByStaffRole(String staffRole);

    // Find staff by availability (e.g., "Available", "Unavailable")
    List<Staff> findByAvailability(String availability);

    // Find staff by name (exact match)
    List<Staff> findByStaffName(String staffName);
}
