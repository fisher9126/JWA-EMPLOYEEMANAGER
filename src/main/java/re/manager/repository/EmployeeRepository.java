package re.manager.repository;




import org.springframework.data.jpa.repository.JpaRepository;
import re.manager.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
