package org.example.hrm.controller;

import org.example.hrm.dto.CandidateApplyDTO;
import org.example.hrm.entity.Candidate;
import org.example.hrm.service.CandidateService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping("/apply")
    public ResponseEntity<?> apply(@Valid @ModelAttribute CandidateApplyDTO dto) throws Exception {
        Candidate saved = candidateService.apply(dto);
        return ResponseEntity.status(201).body(saved);
    }
}