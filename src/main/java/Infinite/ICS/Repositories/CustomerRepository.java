package Infinite.ICS.Repositories;
import Infinite.ICS.Entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    public Customer findById(long id);
}