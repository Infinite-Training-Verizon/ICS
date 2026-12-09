package Infinite.ICS.Services;
import Infinite.ICS.Entities.Customer;
import Infinite.ICS.Entities.CustomerOrder;
import Infinite.ICS.Repositories.CustomerOrderRepository;
import Infinite.ICS.Repositories.CustomerRepository;
import Infinite.ICS.ResponseDTO.CustomerRequest;
import Infinite.ICS.ResponseDTO.CustomerResponse;
import Infinite.ICS.ResponseDTO.OrderRequest;
import Infinite.ICS.ResponseDTO.OrderResponse;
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

    public CustomerResponse createCustomer(CustomerRequest request) {
        Customer customer = new Customer(request.name(),request.email());
        Customer savedCustomer = customerRepository.save(customer);
        return new CustomerResponse(savedCustomer.getId(), savedCustomer.getName(),savedCustomer.getEmail());
    }

    public OrderResponse createOrder(Long customerId, OrderRequest request) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found: " + customerId));

        CustomerOrder order = new CustomerOrder(request.getItemName(), customer);
        CustomerOrder savedOrder = orderRepository.save(order);

        return new OrderResponse(savedOrder.getId(), savedOrder.getItemName());
    }

    public List<OrderResponse> getOrdersForCustomer(Long customerId) {
        Customer customer = findCustomer(customerId);
        List<CustomerOrder> orders = orderRepository.findByCustomer(customer);
        if(orders.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No orders Found for customerID: "  + customerId);
        }

        return orderRepository.findByCustomer(customer).stream()
                .map(order -> new OrderResponse(order.getId(), order.getItemName()))
                .toList();
    }

    private Customer findCustomer(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found"));
    }

//    public record CustomerResponse(Long id, String name) {}
//    public record OrderResponse(Long id, String itemName) {}
}