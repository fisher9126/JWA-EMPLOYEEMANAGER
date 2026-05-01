package re.manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.manager.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
