package org.example.hrm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentDTO {

    @NotBlank(message = "Department name must not be blank")
    @Size(min = 5, max = 50)
    private String name;

    @Size(max = 100)
    private String description;
}
