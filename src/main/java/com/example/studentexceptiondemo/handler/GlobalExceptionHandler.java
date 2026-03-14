package com.example.studentexceptiondemo.handler;

import com.example.studentexceptiondemo.exception.StudentNotFoundException;
import com.example.studentexceptiondemo.exception.InvalidInputException;
import com.example.studentexceptiondemo.model.ErrorResponse;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorResponse handleStudentNotFound(StudentNotFoundException ex){

        return new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                404
        );
    }

    @ExceptionHandler(InvalidInputException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ErrorResponse handleInvalidInput(InvalidInputException ex){

        return new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                400
        );
    }
}