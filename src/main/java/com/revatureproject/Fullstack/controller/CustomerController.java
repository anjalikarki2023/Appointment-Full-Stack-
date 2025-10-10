package com.revatureproject.Fullstack.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.revatureproject.Fullstack.model.Customer;
import com.revatureproject.Fullstack.repository.CustomerRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/customers")
public class CustomerController {
	
	
	private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);
	
	
	
	/*
	 * API - Application programming interface - communication between request and
	 * response(entry point where our request starts executing)
	 * 
	 * REST API - Representational state transfer API - to handle HTTP web requests
	 * 
	 * Http methods for REST API
	 * 
	 * post - create/save(all operations) get - fetch/read/retrieve put/patch -
	 * update delete - delete
	 * 
	 * exception handling - try catch - try monitors code for exception catch
	 * handles it throw - manually throw exception out of method (both unchecked and
	 * checked exception) throws - if throw is throwing checked exception then it is
	 * mandatorily asks to add throws inside method definition
	 * 
	 * Loggers - used to log messages for the application which helps in tracing of the application easily
	 * It maintains the hierarchical history of the application
	 * 4 levels of loggers - 
	 * info - to give information about the application
	 * warn - to give warning messages
	 * error - to display errors/exceptions in application
	 * debug - to run application in debug mode and display logs
	 */
	
	
	@Autowired
	private CustomerRepository customerRepository;
	
	// @RequestBody - it takes input from front end in the form of json and passes it to API
	@PostMapping
	public ResponseEntity<?> createCustomer(@RequestBody Customer customer) {
		logger.info("creating customer..");
		
			Customer SavedCustomer = customerRepository.save(customer);
		
			logger.info("createCustomer API has ended");
		return ResponseEntity.status(HttpStatus.CREATED).body(SavedCustomer);

}
	
	//@PathVariable - is sent inside end url itself as input
	@GetMapping("/{id}")
	public ResponseEntity<?> getCustomerById(@PathVariable Long id) {
		  Optional<Customer> customer = customerRepository.findById(id);
	        if (customer.isPresent()) {
	            return ResponseEntity.ok(customer.get());
	        } else {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer not found");
	        }
	    }
	
	@GetMapping
	public ResponseEntity<List<Customer>> getAllCustomers(){
		
		List<Customer> customers = customerRepository.findAll();
		return ResponseEntity.ok(customers);
	}

	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable Long id) {
		  if (customerRepository.existsById(id)) {
	            customerRepository.deleteById(id);
	            return ResponseEntity.ok("Customer deleted successfully!");
	        } else {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer not found");
	        }
	    }

	  @PutMapping("/{id}")
	    public ResponseEntity<?> updateCustomer(@PathVariable Long id, @RequestBody Customer updatedCustomer) {
		  Optional<Customer> customerOpt = customerRepository.findById(id);

		    if (customerOpt.isPresent()) {
		        Customer existing = customerOpt.get();
		        existing.setCustomerName(updatedCustomer.getCustomerName());
		        existing.setEmail(updatedCustomer.getEmail());
		        existing.setMobileno(updatedCustomer.getMobileno());
		        existing.setAddress(updatedCustomer.getAddress());
		        existing.setPassword(updatedCustomer.getPassword());

		        Customer saved = customerRepository.save(existing);
		        return ResponseEntity.ok(saved);
		    } else {
		        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer not found");
		    }	   	     
	  }
	  @PostMapping("/login")
	    public ResponseEntity<?> loginCustomer(@RequestBody Customer loginRequest) {
	     

	        Optional<Customer> customerOpt = customerRepository.findByEmail(loginRequest.getEmail());

	        if (customerOpt.isPresent()) {
	            Customer customer = customerOpt.get();
	            if (customer.getPassword().equals(loginRequest.getPassword())) {

	                return ResponseEntity.ok(customer);
	            } else {
	               
	                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	            }
	        } else {

	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer not found");
	        }
	    }
	  
}
