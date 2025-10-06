package in.sp.main;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.entity.Customer;
import in.sp.main.service.CustomerService;
import in.sp.main.service.CustomerServiceImpl;
@SpringBootApplication
public class CustomerManagementApplication {

	public static void main(String[] args)
	{
		
		
		ApplicationContext context = SpringApplication.run(CustomerManagementApplication.class, args);

		CustomerService customerService = context.getBean(CustomerServiceImpl.class);
	
		Customer customer = new Customer();
		
		customer.setCid(105);
		customer.setName("Kamal");
		customer.setEmail("kamal@gmail.com");
		customer.setAddress("Mumbai");
		
//		====================== insert ===================================
		
//		boolean status = customerService.addCustomer(customer);
//		
//		if(status)
//		{
//			System.out.println("Insertion Success..");
//		}
//		else
//		{
//			System.out.println("Insertion failed..");
//		}
//		
//		======================== update ==================================
		
//		boolean status = customerService.updateCustomer(2,"Pune");
//		if(status)
//		{
//			System.out.println("Update success...");
//		}
//		else
//		{
//			System.out.println("Updation failed...");
//		}
		
		
//		======================== Delete ==================================
		
//		boolean status = customerService.deleteCustomer(2);
//		
//		if(status)
//			{
//				System.out.println("Deleted success...");
//			}
//			else
//			{
//				System.out.println("Deleted failed...");
//			}
		
		
//		======================== get All customers ==================================
		
//		List <Customer> customerList = customerService.getAllCustomersDetail();
//		
//		for(Customer cst: customerList)
//		{
//			System.out.println("Id: "+ cst.getId());
//			System.out.println("Customer Id : "+ cst.getCid());
//			System.out.println("Customer name : "+ cst.getName());
//			System.out.println("Email : "+ cst.getEmail());
//			System.out.println("Address : "+ cst.getAddress());
//		}
//		System.out.println("======================================");
		
//		========================= get customer details ==================
		
		
		Customer cst = customerService.getCustDetailsById(3);
		
		if(cst != null)
		{
			System.out.println("--------------------------------");
			System.out.println("Id : "+ cst.getId());
			System.out.println("Customer Id : "+ cst.getCid());
			System.out.println("Customer Name : "+ cst.getName());
			System.out.println("Customer Email : "+ cst.getEmail());
			System.out.println("Customer Name : "+ cst.getName());
			System.out.println("--------------------------------");
		}
		else
		{
			System.out.println("No data found...");
		}
		
	}

}
