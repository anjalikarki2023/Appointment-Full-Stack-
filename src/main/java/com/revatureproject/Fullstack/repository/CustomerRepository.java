package com.revatureproject.Fullstack.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revatureproject.Fullstack.model.Customer;


public interface CustomerRepository extends JpaRepository<Customer,Long>{
	 Optional<Customer> findByEmail(String email);
	 
	 Optional<Customer> findByMobileno(String mobileno);
	 
}


	


