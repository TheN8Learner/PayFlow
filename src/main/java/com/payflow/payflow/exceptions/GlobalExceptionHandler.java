package com.payflow.payflow.exceptions;

import org.springframework.data.domain.DomainEvents;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.net.http.WebSocket;
import java.time.LocalDateTime;
import java.util.Locale;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleCustomerNotFound(CustomerNotFoundException e, WebRequest request){
        HttpStatus status = HttpStatus.NOT_FOUND;

        ApiErrorResponse errorResponse = new ApiErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleOrderNotFound(OrderNotFoundException e, WebRequest request){
        HttpStatus status = HttpStatus.NOT_FOUND;

        ApiErrorResponse errorResponse = new ApiErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri", "")
        );

        return new ResponseEntity<>(errorResponse, status);
    }
    
    @ExceptionHandler(ProductNotFoundException.class)
    public  ResponseEntity<ApiErrorResponse> handleProductNotFound(ProductNotFoundException e, WebRequest request){
        HttpStatus status = HttpStatus.NOT_FOUND;
        
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri", "")
        );
        
        return  new ResponseEntity<>(apiErrorResponse, status);
    }
}
