package org.example.hrm.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String cvUrl;
    public Candidate() {
    }

    public Candidate(String name, String email, String cvUrl) {
        this.name = name;
        this.email = email;
        this.cvUrl = cvUrl;
    }
}