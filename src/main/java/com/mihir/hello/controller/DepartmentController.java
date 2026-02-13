package com.mihir.hello.controller;

import com.mihir.hello.entity.Department;
import com.mihir.hello.error.DepartmentNotFoundException;
import com.mihir.hello.service.DepartmentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    private final Logger LOGGER = LoggerFactory.getLogger(DepartmentController.class);
    @PostMapping("/department")
    public Department saveDepartment(@Valid @RequestBody Department department) {
        LOGGER.info("Inside saveDepartment of DepartmentController");
        // DepartmentService service = new DepartmentServiceImpl();
        return departmentService.saveDepartment(department);
    }

    @GetMapping("/department/{id}")
    public Department getDepartmentById(@PathVariable Long id) throws DepartmentNotFoundException {
        LOGGER.info("Inside getDepartmentById of DepartmentController");
        return departmentService.getDepartmentById(id);
    }

    @DeleteMapping("/department/{id}")
    public String deleteDepartmentById(@PathVariable Long id) {
        departmentService.deleteDepartmentById(id);
        return "Department "+ id +" deleted successfully";
    }

    @GetMapping("/departments")
    public java.util.List<Department> getDepartments() {
        return departmentService.getDepartments();
    }

    @PutMapping("/department/{id}")
    public Department updateDepartment(@PathVariable Long id, @RequestBody Department department) {
//        Department depDB = departmentService.getDepartmentById(id);
//        depDB.setDepartmentName(department.getDepartmentName());
//        depDB.setDepartmentCode(department.getDepartmentCode());
//        depDB.setDepartmentAddress(department.getDepartmentAddress());
//        return departmentService.saveDepartment(depDB);
        return departmentService.UpdateDepartment(id, department);
    }
}
