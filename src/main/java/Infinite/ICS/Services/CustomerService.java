package Infinite.ICS.Services;

import Infinite.ICS.Entity.CustomerEntity;
import Infinite.ICS.Entity.Employee;
import Infinite.ICS.Repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerService {

   private EmployeeRepository employeeRepository;
    public List<Employee> findEmpDetailsById(Long Id) {
        return employeeRepository.findById(Id);
    }
}
