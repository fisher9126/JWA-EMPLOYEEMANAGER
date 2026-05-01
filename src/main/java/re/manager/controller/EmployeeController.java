package re.manager.controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import re.manager.entity.Employee;
import re.manager.repository.DepartmentRepository;
import re.manager.repository.EmployeeRepository;
import re.manager.service.CloudinaryService;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepo;
    private final DepartmentRepository departmentRepo;
    private final CloudinaryService cloudinaryService;
    
    

    private final String UPLOAD_DIR = "uploads/";

    public EmployeeController(EmployeeRepository employeeRepo, DepartmentRepository departmentRepo, CloudinaryService cloudinaryService) {
        this.employeeRepo = employeeRepo;
        this.departmentRepo = departmentRepo;
        this.cloudinaryService = cloudinaryService;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("employees", employeeRepo.findAll());
        return "employees/list";
    }

    // FORM
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentRepo.findAll());
        return "employees/create";
    }


    @PostMapping("/save")
    public String save(@ModelAttribute Employee employee,
                       @RequestParam("file") MultipartFile file) {

        try {
            if (!file.isEmpty()) {
                String imageUrl = cloudinaryService.uploadFile(file);
                employee.setAvatar(imageUrl);
            }

            employeeRepo.save(employee);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/employees";
    }
}