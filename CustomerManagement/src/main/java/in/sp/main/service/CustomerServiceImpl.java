package in.sp.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entity.Customer;
import in.sp.main.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService
{

	@Autowired
	CustomerRepository customerRepository;
	
	@Override
	public boolean addCustomer(Customer customer) 
	{
		try {
			
			customerRepository.save(customer);
			return true;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean updateCustomer(int id, String address) 
	{
		
		try {
			Optional<Customer> optional  = customerRepository.findById(id);
			
			Customer cst = optional.get();
			cst.setAddress(address);
			customerRepository.save(cst);
			
			return true;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return false;
		}
		
	}

	@Override
	public boolean deleteCustomer(int id) 
	{
		try {
			
			customerRepository.deleteById(id);
			return true;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return true;			
		}
		
	}

//	  ---------------------get all customers detail---------------

	@Override
	public List<Customer> getAllCustomersDetail() 
	{
		return customerRepository.findAll();
	}

	

//	======================== get customer details by Id ============================
	
	@Override
	public Customer getCustDetailsById(int id) 
	{
		Optional<Customer> optional = customerRepository.findById(id);
		if(optional.isPresent())
		{
			return optional.get();
		}
		else
		{
			return null;
		}
	}
}
