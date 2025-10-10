package com.revatureproject.Fullstack.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.revatureproject.Fullstack.model.Staff;
import com.revatureproject.Fullstack.repository.StaffRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/staff")
public class StaffController {

    @Autowired
    private StaffRepository staffRepository;

    // CREATE
    @PostMapping
    public ResponseEntity<Staff> createStaff(@RequestBody Staff staff) {
        Staff savedStaff = staffRepository.save(staff);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStaff);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Staff>> getAllStaff(@RequestParam(required = false) String role,
                                                   @RequestParam(required = false) String availability) {
        List<Staff> staffList;

        if (role != null) {
            staffList = staffRepository.findByStaffRole(role);
        } else if (availability != null) {
            staffList = staffRepository.findByAvailability(availability);
        } else {
            staffList = staffRepository.findAll();
        }

        return ResponseEntity.ok(staffList);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getStaffById(@PathVariable Long id) {
        Optional<Staff> staff = staffRepository.findById(id);
        if (staff.isPresent()) {
            return ResponseEntity.ok(staff.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Staff not found");
        }
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStaff(@PathVariable Long id, @RequestBody Staff updatedStaff) {
    	 Optional<Staff> staffOpt = staffRepository.findById(id);

    	    if (staffOpt.isPresent()) {
    	        Staff existing = staffOpt.get();
    	        existing.setStaffName(updatedStaff.getStaffName());
    	        existing.setStaffRole(updatedStaff.getStaffRole());
    	        existing.setAvailability(updatedStaff.getAvailability());

    	        Staff saved = staffRepository.save(existing);
    	        return ResponseEntity.ok(saved);
    	    } else {
    	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Staff not found");
    	    }
    	    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStaff(@PathVariable Long id) {
        if (staffRepository.existsById(id)) {
            staffRepository.deleteById(id);
            return ResponseEntity.ok("Staff deleted successfully!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Staff not found");
        }
        
    }
}
