package com.dada.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.dada.exception.ResourceNotFoundException;
import com.dada.model.Customer;
import com.dada.repo.CustomerRepository;

@Service
public class CustomerService
{
	@Autowired
	CustomerRepository customerRepository;
	
	public Customer addCustomer(Customer customer)
	{
		return customerRepository.save(customer);
	}
	
	public List<Customer> getCustomers()
	{
		return customerRepository.findAll();
	}

	public Customer getCustomerById(int custId)
	{
		return customerRepository.findById(custId).orElseThrow(()-> new ResourceNotFoundException("ID NOT FOUND"));
	}
	
	public Customer updateCustomer(Customer customer)
	{
		Customer oldCust = customerRepository.findById(customer.getCustId()).orElseThrow(()-> new ResourceNotFoundException("ID NOT FOUND"));
		oldCust.setCustName(customer.getCustName());
		oldCust.setCustAdd(customer.getCustAdd());
		customerRepository.save(oldCust);
		return oldCust;
	}
	
	public String deleteCustomer(int custId)
	{
		Customer customer=customerRepository.findById(custId).orElseThrow(()-> new ResourceNotFoundException("ID NOT FOUND"));
		customerRepository.delete(customer);
		return "Record Deleted";
	}
}

