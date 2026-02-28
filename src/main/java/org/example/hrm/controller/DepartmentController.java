package org.example.hrm.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hrm.common.ApiResponse;
import org.example.hrm.dto.DepartmentDTO;
import org.example.hrm.entity.Department;
import org.example.hrm.repository.DepartmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentRepository repository;

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(
            @Valid @RequestBody DepartmentDTO dto) {

        Department department = Department.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();

        Department saved = repository.save(department);

        ApiResponse<Department> response = ApiResponse.<Department>builder()
                .status("SUCCESS")
                .message("Department created successfully")
                .data(saved)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}