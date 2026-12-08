package Infinite.ICS.Services;
import Infinite.ICS.Entity.CustomerEntity;
import lombok.extern.log4j.Log4j2;

import Infinite.ICS.Entity.Employee;
import Infinite.ICS.Repository.EmployeeRepository;


import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@Slf4j
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> findEmpDetailsById(Long id) {
        log.info("Finding employee details by id {}", id);
        List<Employee> emp = employeeRepository.findAllById(List.of(id));
        if (emp.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employees Not Found");
        } else {
            return emp;
        }
    }

    public List<Employee> findAllEmployees() {
        log.info("Find All Employees");
        return employeeRepository.findAll();
    }

    public Employee savingEmployee(Employee employee) {
        log.info("Saving Employee");
        return employeeRepository.save(employee);
    }

    public List<Employee> savingAllEmployees(List<Employee> employees) {
        return employeeRepository.saveAll(employees);
    }

    public Employee updateEmployee(Long id, Employee request) {

        log.info("Updating employee with id {}", id);

        Employee employee = employeeRepository.findById(id).
                orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found" + id));
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());
        return employeeRepository.save(employee);
    }


    public List<Employee> getCustomersSortedByBalance(boolean descending) {
        List<Employee> employees = employeeRepository.findAll();
        List<Employee> sortedEmployees = new ArrayList<>();
        for(Employee employee : employees) {
            sortedEmployees.add(employee);
        }
        sortedEmployees.sort(sortingBalance(descending));
        return sortedEmployees;
    }

    public Comparator<Employee> sortingBalance(boolean descending) {
        Comparator<Employee> comparator = Comparator.comparingDouble(Employee::getSalary);
        if(descending) {
            comparator = comparator.reversed();
        }
        return comparator;
    }
}
