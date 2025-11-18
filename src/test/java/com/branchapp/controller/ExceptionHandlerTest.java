package com.branchapp.controller;

import com.branchapp.model.ErrorResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;


@SpringBootTest
public class ExceptionHandlerTest {

    @Autowired
    private ExceptionHandler exceptionHandler;


    @Test
    public void should_create_response_from_exception() throws Exception {

        // setup
        final HttpStatusCode notFound = HttpStatus.NOT_FOUND;
        final String errorReason = "user not found";
        final ErrorResponse expectedError = new ErrorResponse(notFound, errorReason);
        final ResponseEntity<ErrorResponse> expected = new ResponseEntity<>(expectedError, notFound);
        final ResponseStatusException responseStatusException = new ResponseStatusException(notFound,  errorReason);

        // run test
        final ResponseEntity<ErrorResponse> actual = exceptionHandler.handleException(responseStatusException);

        // verify
        assertEquals(expected, actual);

    }
}
