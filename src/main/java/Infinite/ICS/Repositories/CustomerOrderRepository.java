package Infinite.ICS.Repositories;
import Infinite.ICS.Entities.Customer;
import Infinite.ICS.Entities.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {

    List<CustomerOrder> findByCustomer(Customer customer);
}