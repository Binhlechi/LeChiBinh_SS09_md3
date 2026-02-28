package org.example.hrm.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
public class CandidateApplyDTO {

    private String name;
    private String email;
    private MultipartFile cvFile;
}