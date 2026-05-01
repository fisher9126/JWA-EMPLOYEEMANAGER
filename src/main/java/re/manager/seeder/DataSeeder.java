package re.manager.seeder;



import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import re.manager.entity.Department;
import re.manager.entity.Employee;
import re.manager.repository.DepartmentRepository;
import re.manager.repository.EmployeeRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final DepartmentRepository departmentRepo;
    private final EmployeeRepository employeeRepo;

    public DataSeeder(DepartmentRepository departmentRepo, EmployeeRepository employeeRepo) {
        this.departmentRepo = departmentRepo;
        this.employeeRepo = employeeRepo;
    }

    @Override
    public void run(String... args) {

        if (departmentRepo.count() == 0) {

            Department it = new Department();
            it.setName("IT");
            it.setLocation("Hanoi");

            Department hr = new Department();
            hr.setName("HR");
            hr.setLocation("Saigon");

            departmentRepo.save(it);
            departmentRepo.save(hr);

            Employee e1 = new Employee();
            e1.setName("Nguyen Van A");
            e1.setAge(22);
            e1.setStatus("ACTIVE");
            e1.setDepartment(it);

            Employee e2 = new Employee();
            e2.setName("Tran Thi B");
            e2.setAge(25);
            e2.setStatus("INACTIVE");
            e2.setDepartment(hr);

            employeeRepo.save(e1);
            employeeRepo.save(e2);
        }
    }
}