package com.mihir.hello.repository;

import com.mihir.hello.entity.Department;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class DepartmentRepositoryTest {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private TestEntityManager entityManager;

    @BeforeEach
    void setUp() {
        Department department = Department.builder()
                .departmentName("HR")
                .departmentAddress("17 Fest Road")
                .departmentCode("HR")
                .build();
        entityManager.persist(department);
    }

    @Test
    public void testFindById() {
        Department department = departmentRepository.findById(1L).get();
        assertNotNull(department);
        assertEquals("HR", department.getDepartmentName());
    }
}