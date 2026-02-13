package com.mihir.hello.service;

import com.mihir.hello.entity.Department;
import com.mihir.hello.error.DepartmentNotFoundException;
import com.mihir.hello.repository.DepartmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DepartmentServiceTest {

    @Autowired
    private DepartmentService departmentService;

    @MockitoBean
    private DepartmentRepository departmentRepository;

    @BeforeEach
    void setUp() {
        Department department = Department.builder()
                .departmentName("Engineering")
                .departmentAddress("1 Tech Road")
                .departmentCode("ENG")
                .departmentId(1L)
                .build();

        Mockito.when(departmentRepository.findById(1L)).thenReturn(java.util.Optional.of(department));
        Mockito.when(departmentRepository.findById(2L)).thenReturn(java.util.Optional.empty());
    }

    @Test
    @DisplayName("Get Department by ID - Success")
    public void getDepartmentById() throws DepartmentNotFoundException {
        Long id = 1L;
//        assertNotNull(departmentService.getDepartmentById(id));
        assertEquals(id, departmentService.getDepartmentById(id).getDepartmentId());
    }

    @Test
    @DisplayName("Get Department by ID - Not Found")
    public void getDepartmentById_NotFound() {
        Long id = 2L;
        assertThrows(DepartmentNotFoundException.class, () -> {
            departmentService.getDepartmentById(id);
        });
    }
}