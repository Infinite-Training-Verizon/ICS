package Infinite.ICS.Controller;

import Infinite.ICS.Entity.CustomerEntity;
import Infinite.ICS.Entity.Employee;
import Infinite.ICS.Services.CustomerService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@NoArgsConstructor
@AllArgsConstructor
public class CustomerController {

    private CustomerService customerService;

    @GetMapping
    public List<Employee> getEmpDetails(long Id) {
        return customerService.findEmpDetailsById(Id);
//regtlkasdhfkhas

    }
}
