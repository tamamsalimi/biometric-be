package id.co.barito.biometric.service;

import id.co.barito.biometric.entity.Employee;
import id.co.barito.biometric.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepo;

    public Employee createEmployee(String code, String name, String email) {

        Employee emp = new Employee();
        emp.setEmployeeCode(code);
        emp.setFullName(name);
        emp.setEmail(email);
        emp.setCreatedAt(LocalDateTime.now());

        return employeeRepo.save(emp);
    }

    public Employee getById(UUID id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }
    
    public Employee getEmployeeByCode(String code) {
        return employeeRepo.findByEmployeeCode(code).orElse(null);
    }
}
