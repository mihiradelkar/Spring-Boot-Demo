package com.mihir.hello.controller;

import com.mihir.hello.entity.Department;
import com.mihir.hello.error.DepartmentNotFoundException;
import com.mihir.hello.service.DepartmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DepartmentController.class)
class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DepartmentService departmentService;

    private Department department;
    @BeforeEach
    void setUp() {
        department = Department.builder()
                .departmentName("Engineering")
                .departmentAddress("1 Tech Road")
                .departmentCode("ENG")
                .departmentId(1L)
                .build();
    }

    @Test
    void saveDepartment() throws Exception {
        Department inputDepartment = Department.builder()
                .departmentName("Engineering")
                .departmentAddress("1 Tech Road")
                .departmentCode("ENG")
                .build();
        Mockito.when(departmentService.saveDepartment(inputDepartment)).thenReturn(department);

        mockMvc.perform(post("/department")
                .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                .content("{\"departmentName\":\"Engineering\",\"departmentAddress\":\"1 Tech Road\",\"departmentCode\":\"ENG\"}"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.departmentName").value(department.getDepartmentName()))
                .andExpect(MockMvcResultMatchers.jsonPath("$.departmentAddress").value(department.getDepartmentAddress()))
                .andExpect(MockMvcResultMatchers.jsonPath("$.departmentCode").value(department.getDepartmentCode()));
    }

    @Test
    void getDepartmentById() throws Exception {
        Mockito.when(departmentService.getDepartmentById(1L)).thenReturn(department);
            mockMvc.perform(get("/department/1"))
                    .andExpect(status().isOk())
                    .andExpect(MockMvcResultMatchers.jsonPath("$.departmentName").value(department.getDepartmentName()))
                    .andExpect(MockMvcResultMatchers.jsonPath("$.departmentAddress").value(department.getDepartmentAddress()))
                    .andExpect(MockMvcResultMatchers.jsonPath("$.departmentCode").value(department.getDepartmentCode()));
    }
}