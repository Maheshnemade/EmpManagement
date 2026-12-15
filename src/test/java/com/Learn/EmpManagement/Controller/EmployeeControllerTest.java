
package com.Learn.EmpManagement.Controller;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.Learn.EmpManagement.DTO.EmployeeDto;
import com.Learn.EmpManagement.Service.EmployeeService;

@WebMvcTest(EmployeeController.class)
@AutoConfigureMockMvc(addFilters = false)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    // TEST 1: Get all employees successfully.
    @Test
    void getAllEmployees_ShouldReturnEmptyList() throws Exception {

        when(employeeService.getAllEmployees())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/employees/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verify(employeeService).getAllEmployees();
    }

    // TEST 2: Search employees successfully.
    @Test
    void searchEmployees_ShouldReturnMatchingEmployees() throws Exception {

        EmployeeDto employee = new EmployeeDto(
                1L,
                "Alex",
                "Morgan",
                "alex.morgan@example.com",
                "Software Engineer",
                "Engineering"
        );

        when(employeeService.searchEmployees("Alex"))
                .thenReturn(List.of(employee));

        mockMvc.perform(get("/api/employees/search")
                        .param("q", "Alex"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Alex"))
                .andExpect(jsonPath("$[0].lastName").value("Morgan"))
                .andExpect(jsonPath("$[0].email").value("alex.morgan@example.com"))
                .andExpect(jsonPath("$[0].role").value("Software Engineer"))
                .andExpect(jsonPath("$[0].department").value("Engineering"));

        verify(employeeService).searchEmployees("Alex");
    }

    // TEST 3: Return an empty list when no employees match.
    @Test
    void searchEmployees_ShouldReturnEmptyList_WhenNoMatchesFound()
            throws Exception {

        when(employeeService.searchEmployees("Unknown"))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/employees/search")
                        .param("q", "Unknown"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verify(employeeService).searchEmployees("Unknown");
    }

    // TEST 4: Return an empty list when the query is blank.
    @Test
    void searchEmployees_ShouldReturnEmptyList_WhenQueryIsBlank()
            throws Exception {

        mockMvc.perform(get("/api/employees/search")
                        .param("q", " "))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verifyNoInteractions(employeeService);
    }

    // TEST 5: Return an empty list when the query is missing.
    @Test
    void searchEmployees_ShouldReturnEmptyList_WhenQueryIsMissing()
            throws Exception {

        mockMvc.perform(get("/api/employees/search"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verifyNoInteractions(employeeService);
    }

    // TEST 6: Trim whitespace before searching.
    @Test
    void searchEmployees_ShouldTrimQueryBeforeSearching()
            throws Exception {

        when(employeeService.searchEmployees("Alex"))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/employees/search")
                        .param("q", "  Alex  "))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verify(employeeService).searchEmployees("Alex");
    }
}
