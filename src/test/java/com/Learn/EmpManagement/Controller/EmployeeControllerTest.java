
package com.Learn.EmpManagement.Controller;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.util.Collections;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.Learn.EmpManagement.Service.EmployeeService;

@WebMvcTest(EmployeeController.class)
@AutoConfigureMockMvc(addFilters = false)
class EmployeeControllerTest {

    // Used to simulate HTTP requests.
    @Autowired
    private MockMvc mockMvc;

    // Mock service dependency.
    @MockitoBean
    private EmployeeService employeeService;

    // TEST 1: Get all employees successfully.
    @Test
    void getAllEmployees_ShouldReturnEmptyList() throws Exception {

        // ARRANGE
        when(employeeService.getAllEmployees())
                .thenReturn(Collections.emptyList());

        // ACT + ASSERT
        mockMvc.perform(get("/api/employees/all"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$").isArray())

                .andExpect(jsonPath("$.length()").value(0));

        // VERIFY
        verify(employeeService).getAllEmployees();
    }
}
