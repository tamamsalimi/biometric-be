package id.co.barito.biometric.controller;

import id.co.barito.biometric.dto.EmployeeRequest;
import id.co.barito.biometric.dto.EmployeeResponse;
import id.co.barito.biometric.entity.Employee;
import id.co.barito.biometric.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody EmployeeRequest request) {

        Employee emp = employeeService.createEmployee(
                request.getCode(),
                request.getName(),
                request.getEmail()
        );

        return ResponseEntity.ok(emp);
    }

    @GetMapping("/{code}")
    public ResponseEntity<EmployeeResponse> getEmployeeByCode(@PathVariable String code) {

        Employee employee = employeeService.getEmployeeByCode(code);

        if (employee == null) {
            return ResponseEntity.notFound().build();
        }

        EmployeeResponse response = new EmployeeResponse();
        response.setCode(employee.getEmployeeCode());
        response.setId(employee.getId());
        response.setName(employee.getFullName());
        response.setEmail(employee.getEmail());
        return ResponseEntity.ok(response);
    }
}
