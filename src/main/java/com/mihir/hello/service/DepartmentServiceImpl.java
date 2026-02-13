package com.mihir.hello.service;

import com.mihir.hello.controller.DepartmentController;
import com.mihir.hello.entity.Department;
import com.mihir.hello.error.DepartmentNotFoundException;
import com.mihir.hello.repository.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    private final Logger LOGGER = LoggerFactory.getLogger(DepartmentServiceImpl.class);


    @Override
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long id) throws DepartmentNotFoundException {
        Optional<Department> department =  departmentRepository.findById(id);
        if (department.isEmpty()) {
            LOGGER.error("Department not found with id: " + id);
            throw new DepartmentNotFoundException("Department not found with id: " + id);
        }
        LOGGER.info("Department found with id: " + id);
        return department.get();
    }

    @Override
    public void deleteDepartmentById(Long id) {
        departmentRepository.deleteById(id);
    }

    @Override
    public Department UpdateDepartment(Long id, Department department) {
        Department depDB = departmentRepository.findById(id).get();
        if (department.getDepartmentName() != null && !department.getDepartmentName().isEmpty()) {
            depDB.setDepartmentName(department.getDepartmentName());
        }
        if (department.getDepartmentCode() != null && !department.getDepartmentCode().isEmpty()) {
            depDB.setDepartmentCode(department.getDepartmentCode());
        }
        if (department.getDepartmentAddress() != null && !department.getDepartmentAddress().isEmpty()) {
            depDB.setDepartmentAddress(department.getDepartmentAddress());
        }
        return departmentRepository.save(depDB);
    }
}
