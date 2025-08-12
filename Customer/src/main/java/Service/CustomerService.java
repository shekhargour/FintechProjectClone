package Service;



	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

import Dto.CustomerRequestDTO;
import Model.Customer;
import Repository.CustomerRepository;

	@Service
	public class CustomerService {

	    @Autowired
	    private CustomerRepository customerRepository;

	    /**
	     * Add a new customer to the database.
	     * @param dto CustomerRequestDTO containing customer details.
	     * @return The saved Customer entity.
	     */
	    public Customer addCustomer(CustomerRequestDTO dto) {
	        Customer customer = new Customer();
	        customer.setName(dto.getName());
	        customer.setMobileNo(dto.getMobileNo());
	        customer.setAadharNo(dto.getAadharNo());
	        customer.setOs(dto.getOs());
	        customer.setBankAccount(dto.getBankAccount());
	        customer.setIfsc(dto.getIfsc());
	        customer.setBankName(dto.getBankName());
	        customer.setBranchLocation(dto.getBranchLocation());
	        customer.setPaymentUniqueAddress(dto.getPaymentUniqueAddress());
	        customer.setDob(dto.getDob());
	        return customerRepository.save(customer);
	    }

	    
	    // public Optional<Customer> getCustomerById(Long entryNo)
	    // public List<Customer> getAllCustomers() 
	    // public void deleteCustomer(Long entryNo)
	    // public Customer updateCustomer(Long entryNo, CustomerRequestDTO dto)
	}

	

