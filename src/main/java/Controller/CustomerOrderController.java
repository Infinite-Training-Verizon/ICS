package Controller;
import Services.CustomerOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerOrderController {
     @Autowired
    private final CustomerOrderService service;

    public CustomerOrderController(CustomerOrderService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerOrderService.CustomerResponse createCustomer(@RequestBody CustomerRequest request) {
        return service.createCustomer(request.name());
    }

    @PostMapping("/{customerId}/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerOrderService.OrderResponse createOrder(
            @PathVariable("customerId") Long customerId,
            @RequestBody OrderRequest request) {
        return service.createOrder(customerId, request.itemName());
    }

    @GetMapping("/{customerId}/orders")
    public List<CustomerOrderService.OrderResponse> getOrders(
            @PathVariable("customerId") Long customerId) {
        return service.getOrdersForCustomer(customerId);
    }

    public record CustomerRequest(String name) {}
    public record OrderRequest(String itemName) {}
}