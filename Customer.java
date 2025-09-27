package com.springboot.example.ordermanagement.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name ="customer") //creates table name customer
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Customer {
	@Id //refers primary key
	@Column(name ="customer_id", nullable=false)
	@GeneratedValue(strategy= GenerationType.AUTO)
	private long customerId;
	
	@Column(name ="customer_name", nullable=false)
	private String CustomerName;
	
	@Column(name ="email", nullable=false, unique =true)
	private String email;
	
	@Column(name ="mobileno", nullable=false, unique=true)
	private String mobileno;
	
	@Column(name ="address", nullable=false)
	private String address;
	
	@Column(name ="password", nullable=false)
	private String password;

}
