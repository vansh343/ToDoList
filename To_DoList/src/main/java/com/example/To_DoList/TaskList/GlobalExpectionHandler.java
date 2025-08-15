package com.example.To_DoList.TaskList;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExpectionHandler {

    // Define global exception handling methods here
    // For example, you can handle specific exceptions and return ErrorResponse objects
    // @ExceptionHandler(SomeException.class)
    // public ResponseEntity<ErrorResponse> handleSomeException(SomeException ex) {
    //     ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage(), "Detailed message");
    //     return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    // }    
    
    public ResponseEntity<ErrorResponse> handleException(RuntimeException ex,WebRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage(), "An unexpected error occurred");
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
