package Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

	
}
