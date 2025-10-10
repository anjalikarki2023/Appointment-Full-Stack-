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
@Table(name= "customers") // creates table name customer
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
	@Id
	@Column
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long customerId;
	
	@Column(name ="customer_name", nullable=false)
	private String customerName;
	
	@Column(name ="email", nullable=false, unique =true)
	private String email;
	
	@Column(name ="mobileno", nullable=false, unique=true)
	private String mobileno;
	
	@Column(name ="address", nullable=false)
	private String address;
	
	@Column(name ="password", nullable=false)
	private String password;


	
}
