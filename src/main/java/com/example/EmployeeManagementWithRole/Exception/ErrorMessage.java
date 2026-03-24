package com.example.EmployeeManagementWithRole.Exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ErrorMessage {

    private String message;
    private int code;
    private String statusCode;
    private String path;
    private LocalDateTime time;
}
