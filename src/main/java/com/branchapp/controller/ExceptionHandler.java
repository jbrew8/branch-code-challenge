package com.branchapp.controller;

import com.branchapp.model.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@ControllerAdvice
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleException(ResponseStatusException e) {
        log.error("Received ResponseStatusException", e);
        return ResponseEntity.status(e.getStatusCode())
                .body(new ErrorResponse(e.getStatusCode(), e.getReason()));
    }

}
