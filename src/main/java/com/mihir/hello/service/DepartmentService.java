package com.mihir.hello.service;

import com.mihir.hello.entity.Department;
import com.mihir.hello.error.DepartmentNotFoundException;

import java.util.List;

public interface DepartmentService {
    public Department saveDepartment(Department department);

    public List<Department> getDepartments();

    public Department getDepartmentById(Long id) throws DepartmentNotFoundException;

    public void deleteDepartmentById(Long id);

    public Department UpdateDepartment(Long id, Department department);
}
