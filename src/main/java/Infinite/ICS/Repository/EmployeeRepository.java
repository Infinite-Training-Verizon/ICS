package Infinite.ICS.Repository;

import Infinite.ICS.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Employee findEmpDetails(Long Id);
}
