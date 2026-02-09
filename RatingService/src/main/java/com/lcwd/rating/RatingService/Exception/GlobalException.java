package com.lcwd.rating.RatingService.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>> ResourceNotFoundExceptionMethod(ResourceNotFoundException ex){

        Map<String,Object> map = new HashMap<>();
        map.put("message",ex.getMessage());
        map.put("status", HttpStatus.NOT_FOUND);
        map.put("success",false);

        return  new ResponseEntity<>(map,HttpStatus.NOT_FOUND);


    }


}
