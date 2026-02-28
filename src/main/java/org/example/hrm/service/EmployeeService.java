package org.example.hrm.service;

import org.example.hrm.entity.Employee;
import org.example.hrm.exception.InvalidFileException;
import org.example.hrm.exception.ResourceNotFoundException;
import org.example.hrm.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    private static final long MAX_SIZE = 2 * 1024 * 1024; // 2MB

    public String updateAvatar(Long id, MultipartFile file) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        validateFile(file);

        String uploadDir = "uploads/";
        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        File destination = new File(uploadDir + fileName);

        try {
            file.transferTo(destination);
        } catch (IOException e) {
            throw new InvalidFileException("Không thể lưu file");
        }

        employee.setAvatarUrl("/uploads/" + fileName);
        employeeRepository.save(employee);

        return employee.getAvatarUrl();
    }

    private void validateFile(MultipartFile file) {

        if (file.isEmpty()) {
            throw new InvalidFileException("File không được để trống");
        }

        if (file.getSize() > MAX_SIZE) {
            throw new InvalidFileException("File vượt quá 2MB");
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null ||
                !(fileName.endsWith(".jpg") ||
                        fileName.endsWith(".jpeg") ||
                        fileName.endsWith(".png"))) {
            throw new InvalidFileException("Định dạng file không hợp lệ");
        }
    }
}