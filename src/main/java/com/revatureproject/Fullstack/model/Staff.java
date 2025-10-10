package com.revatureproject.Fullstack.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "staff")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Staff {
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long staffId;
	
@Column(name ="staff_name", nullable=false)
	private String staffName;

@Column(name ="staff_role", nullable=false)
	private String staffRole;

@Column(name ="availability", nullable=false)
	private String availability;


	
	
}

