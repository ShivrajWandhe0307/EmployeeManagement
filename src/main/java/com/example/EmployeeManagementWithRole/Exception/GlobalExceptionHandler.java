package com.example.EmployeeManagementWithRole.Exception;



import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice
public class GlobalExceptionHandler {



    @ExceptionHandler(EmployeeNotFound.class)
    public ResponseEntity<ErrorMessage> handleEmployeeNotFound(EmployeeNotFound ex, HttpServletRequest request){
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.NOT_FOUND.value())
                .statusCode(String.valueOf(HttpStatus.NOT_FOUND))
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errorMessage,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ErrorMessage> handleResourceNotFound(ResourceNotFound ex, HttpServletRequest request)
    {
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.NOT_FOUND.value())
                .statusCode(String.valueOf(HttpStatus.NOT_FOUND))
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
    }

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<ErrorMessage> handleResourceNotFound(UserNotFound ex, HttpServletRequest request)
    {
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.NOT_FOUND.value())
                .statusCode(String.valueOf(HttpStatus.NOT_FOUND))
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
    }


    @ExceptionHandler(UserNameAndPasswordInvalid.class)
    public ResponseEntity<ErrorMessage> handleResourceNotFound(UserNameAndPasswordInvalid ex, HttpServletRequest request)
    {
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.UNAUTHORIZED.value())
                .statusCode(String.valueOf(HttpStatus.UNAUTHORIZED))
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorMessage);
    }




    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorMessage> handleEmployeeNotFound(RuntimeException ex, HttpServletRequest request){
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .statusCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR))
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errorMessage,HttpStatus.INTERNAL_SERVER_ERROR);
    }




}
