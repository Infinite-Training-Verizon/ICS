package Services;
import Entities.Customer;
import Entities.CustomerOrder;
import Repositories.CustomerOrderRepository;
import Repositories.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerOrderService {

    private final CustomerRepository customerRepository;
    private final CustomerOrderRepository orderRepository;

    public CustomerOrderService(
            CustomerRepository customerRepository,
            CustomerOrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
    }

    public CustomerResponse createCustomer(String name) {
        Customer savedCustomer = customerRepository.save(new Customer(name));

        return new CustomerResponse(savedCustomer.getId(), savedCustomer.getName());
    }

    public OrderResponse createOrder(Long customerId, String itemName) {
        Customer customer = findCustomer(customerId);
        CustomerOrder order = new CustomerOrder(itemName, customer);
        CustomerOrder savedOrder = orderRepository.save(order);

        return new OrderResponse(savedOrder.getId(), savedOrder.getItemName());
    }

    public List<OrderResponse> getOrdersForCustomer(Long customerId) {
        Customer customer = findCustomer(customerId);

        return orderRepository.findByCustomer(customer)
                .stream()
                .map(order -> new OrderResponse(order.getId(), order.getItemName()))
                .toList();
    }

    private Customer findCustomer(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found"));
    }

    public record CustomerResponse(Long id, String name) {}
    public record OrderResponse(Long id, String itemName) {}
}