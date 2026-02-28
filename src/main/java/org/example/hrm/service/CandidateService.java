package org.example.hrm.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import org.example.hrm.dto.CandidateApplyDTO;
import org.example.hrm.entity.Candidate;
import org.example.hrm.repository.CandidateRepository;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final Cloudinary cloudinary;

    public CandidateService(CandidateRepository candidateRepository,
                            Cloudinary cloudinary) {
        this.candidateRepository = candidateRepository;
        this.cloudinary = cloudinary;
    }

    @Transactional
    public Candidate apply(CandidateApplyDTO dto) throws IOException {

        MultipartFile file = dto.getCvFile();

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Yêu cầu file là pdf và không được để trống");
        }

        String filename = file.getOriginalFilename();
        if (filename == null || !filename.toLowerCase().endsWith(".pdf")) {
            throw new RuntimeException("Yêu cầu file là pdf và không được để trống");
        }

        Map uploadResult = cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.asMap("resource_type", "raw")
        );

        String cvUrl = uploadResult.get("secure_url").toString();

        Candidate candidate = new Candidate(
                dto.getName(),
                dto.getEmail(),
                cvUrl
        );

        return candidateRepository.save(candidate);
    }
}