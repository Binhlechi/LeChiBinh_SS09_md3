package org.example.hrm.controller;

import org.example.hrm.common.ApiResponse;
import org.example.hrm.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PutMapping("/{id}/avatar")
    public ResponseEntity<ApiResponse<?>> uploadAvatar(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        String avatarUrl = employeeService.updateAvatar(id, file);

        return ResponseEntity.ok(
                ApiResponse.builder()
                        .status("SUCCESS")
                        .message("Upload avatar thành công")
                        .data(avatarUrl)
                        .build()
        );
    }
}