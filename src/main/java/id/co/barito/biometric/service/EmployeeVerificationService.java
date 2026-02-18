package id.co.barito.biometric.service;

import id.co.barito.biometric.entity.Employee;
import id.co.barito.biometric.entity.FaceProfile;
import id.co.barito.biometric.repository.EmployeeRepository;
import id.co.barito.biometric.repository.FaceProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeVerificationService {

    private final EmployeeRepository employeeRepo;
    private final FaceProfileRepository faceRepo;
    private final AzureFaceService azureFaceService;

    public String registerFace(UUID employeeId, byte[] imageBytes) {

        Employee emp = employeeRepo.findById(employeeId)
                .orElseThrow();

        String personId = azureFaceService.createPerson(emp.getFullName());
        String faceId = azureFaceService.addFace(personId, imageBytes);

        FaceProfile fp = new FaceProfile();
        fp.setEmployeeId(employeeId);
        fp.setAzurePersonId(personId);
        fp.setFaceImageUrl(faceId);
        fp.setCreatedAt(LocalDateTime.now());

        faceRepo.save(fp);

        return "Face registered successfully";
    }
}
