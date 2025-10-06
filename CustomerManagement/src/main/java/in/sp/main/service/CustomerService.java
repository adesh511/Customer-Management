package in.sp.main.service;

import java.util.List;

import in.sp.main.entity.Customer;

public interface CustomerService
{
	public boolean addCustomer(Customer customer);
	public boolean updateCustomer(int id, String address);
	public boolean deleteCustomer(int id);
	public List<Customer> getAllCustomersDetail();
	public Customer getCustDetailsById(int id);
}
