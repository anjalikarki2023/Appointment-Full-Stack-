package com.revatureproject.Fullstack.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.revatureproject.Fullstack.model.AppointmentStatus;
import com.revatureproject.Fullstack.model.Appointments;
import com.revatureproject.Fullstack.model.Customer;
import com.revatureproject.Fullstack.model.Staff;
import com.revatureproject.Fullstack.repository.AppointmentsRepository;
import com.revatureproject.Fullstack.repository.CustomerRepository;
import com.revatureproject.Fullstack.repository.StaffRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/appointments")
public class AppointmentsController {


    @Autowired
    private AppointmentsRepository appointmentRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private StaffRepository staffRepository;

    // CREATE appointment
    @PostMapping
    public ResponseEntity<?> createAppointment(@RequestBody Appointments appointment) {

        // Check if customer exists
        Optional<Customer> customerOpt = customerRepository.findById(appointment.getCustomer().getCustomerId());
        if (!customerOpt.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Customer not found");
        }

        // Check if staff exists
        Optional<Staff> staffOpt = staffRepository.findById(appointment.getStaff().getStaffId());
        if (!staffOpt.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Staff not found");
        }

        // Check for overlapping appointments
        boolean conflict = appointmentRepository.existsByStaffAndStartTimeLessThanEqualAndEndTimeGreaterThanEqual(
                staffOpt.get(), appointment.getStartTime(), appointment.getEndTime());

        if (conflict) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Staff already has an appointment during this time");
        }

        appointment.setStatus(AppointmentStatus.BOOKED);
        Appointments savedAppointment = appointmentRepository.save(appointment);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAppointment);
    }

    // READ all appointments
    @GetMapping
    public ResponseEntity<List<Appointments>> getAllAppointments() {
        return ResponseEntity.ok(appointmentRepository.findAll());
    }

    // READ appointment by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getAppointmentById(@PathVariable Long id) {
        Optional<Appointments> appointmentOpt = appointmentRepository.findById(id);
        if (appointmentOpt.isPresent()) {
            return ResponseEntity.ok(appointmentOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Appointment not found");
        }
    }

    // READ appointments by customer
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Appointments>> getAppointmentsByCustomer(@PathVariable Long customerId) {
        List<Appointments> appointments = appointmentRepository.findByCustomer_CustomerId(customerId);
        return ResponseEntity.ok(appointments);
    }

    // READ appointments by staff
    @GetMapping("/staff/{staffId}")
    public ResponseEntity<List<Appointments>> getAppointmentsByStaff(@PathVariable Long staffId) {
        Optional<Staff> staff = staffRepository.findById(staffId);
        if (!staff.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        List<Appointments> appointments = appointmentRepository.findByStaffAndStartTimeBetween(
                staff.get(), LocalDateTime.now().minusYears(1), LocalDateTime.now().plusYears(1));
        return ResponseEntity.ok(appointments);
    }

    // UPDATE (reschedule)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAppointment(@PathVariable Long id, @RequestBody Appointments updated) {
    	 Optional<Appointments> appointmentOpt = appointmentRepository.findById(id);

    	    if (appointmentOpt.isPresent()) {
    	        Appointments existing = appointmentOpt.get();

    	        // Check for overlapping appointments if times changed
    	        if (!existing.getStartTime().equals(updated.getStartTime())
    	                || !existing.getEndTime().equals(updated.getEndTime())) {

    	            boolean conflict = appointmentRepository.existsByStaffAndStartTimeLessThanEqualAndEndTimeGreaterThanEqual(
    	                    existing.getStaff(), updated.getStartTime(), updated.getEndTime());

    	            if (conflict) {
    	                return ResponseEntity.status(HttpStatus.CONFLICT)
    	                        .body("Staff already has an appointment during this time");
    	            }
    	        }

    	        existing.setStartTime(updated.getStartTime());
    	        existing.setEndTime(updated.getEndTime());
    	        existing.setService(updated.getService());
    	        existing.setStatus(updated.getStatus() != null ? updated.getStatus() : existing.getStatus());

    	        Appointments saved = appointmentRepository.save(existing);
    	        return ResponseEntity.ok(saved);
    	    } else {
    	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Appointment not found");
    	    }
    }
    // DELETE (cancel)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancelAppointment(@PathVariable Long id) {
        if (!appointmentRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Appointment not found");
        }
        Appointments appointment = appointmentRepository.findById(id).get();
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
        return ResponseEntity.ok("Appointment cancelled successfully");
    }
}
