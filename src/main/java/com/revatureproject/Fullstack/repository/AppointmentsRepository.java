package com.revatureproject.Fullstack.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revatureproject.Fullstack.model.Appointments;
import com.revatureproject.Fullstack.model.Staff;

public interface AppointmentsRepository extends JpaRepository<Appointments, Long>{
	 List<Appointments> findByStaffAndStartTimeBetween(Staff staff, LocalDateTime start, LocalDateTime end);
	    List<Appointments> findByCustomer_CustomerId(Long customerId);
	    // check for overlaps
	    boolean existsByStaffAndStartTimeLessThanEqualAndEndTimeGreaterThanEqual(Staff staff, LocalDateTime start, LocalDateTime end);
	    List<Appointments> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);
	}


