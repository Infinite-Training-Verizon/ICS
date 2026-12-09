package Infinite.ICS.Controller;
import Infinite.ICS.ResponseDTO.*;
import Infinite.ICS.Services.CustomerOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @PostMapping("CreatingCustomer")
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody CustomerRequest request) {
        return new ResponseEntity<>(service.createCustomer(request), HttpStatus.CREATED);
    }

    @PostMapping("/{customerId}/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(@PathVariable("customerId") Long customerId, @RequestBody OrderRequest request) {
        return service.createOrder(customerId, request);
    }

    @GetMapping("/{customerId}/orders")
    @ResponseStatus(HttpStatus.OK)
    public List<OrderResponse> getOrders(@PathVariable("customerId") Long customerId) {
        return service.getOrdersForCustomer(customerId);
    }

}