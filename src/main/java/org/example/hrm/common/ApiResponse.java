package org.example.hrm.common;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse<T> {

    private String status;   // SUCCESS | FAIL
    private String message;
    private T data;
}
