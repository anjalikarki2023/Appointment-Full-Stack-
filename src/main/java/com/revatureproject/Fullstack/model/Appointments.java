package com.revatureproject.Fullstack.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointments {
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long appointmentId;
	
	@ManyToOne
	  @JoinColumn(name = "customer_id", nullable =false)
	private Customer customer;
	
	@ManyToOne
	  @JoinColumn(name = "staff_id", nullable= false)
	private Staff staff;
	
	@Column (nullable = false)
	private String service;
	
	@Column (nullable = false)
	private LocalDateTime startTime;
	
	@Column (nullable = false)
	private LocalDateTime endTime;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private AppointmentStatus status;

	

}
