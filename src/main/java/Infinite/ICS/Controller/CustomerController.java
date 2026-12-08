package Infinite.ICS.Controller;

import Infinite.ICS.Entity.CustomerEntity;
import Infinite.ICS.Entity.Employee;
import Infinite.ICS.Services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/results")
public class CustomerController {

    @Autowired
    private EmployeeService employeeService;

    public CustomerController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees ")
    public List<Employee> getEmpDetails(@RequestParam("id") Long id) {
        return employeeService.findEmpDetailsById(id);
    }

    @GetMapping("GettingAllEmployees")
    public List<Employee> getAllEmpDetailsInformation() {
        return employeeService.findAllEmployees();
    }

    @PostMapping("Addingemployee")
    @ResponseStatus(HttpStatus.CREATED)
    public Employee updateEmpDetails(@RequestBody Employee employee) {
        return employeeService.savingEmployee(employee);
    }

    @PostMapping("CreatingallEmployees")
    public List<Employee> getEmpDetail(@RequestBody List<Employee> employees) {
        return employeeService.savingAllEmployees(employees);
    }

    @PutMapping("/employees/{id}")
    public Employee updateEmployee(@PathVariable("id") Long id, @RequestBody Employee request) {
        return employeeService.updateEmployee(id, request);
    }

    @GetMapping("/customers")
    public List<Employee> getCustomers(@RequestParam(name = "descending", defaultValue = "true") boolean descending) {

        return EmployeeService.getCustomersSortedByBalance(descending);
    }
}

