package com.example.date.controller;

import com.example.date.dto.CreateDateRequest;
import com.example.date.dto.CreateDateResponse;
import com.example.date.service.DateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DateController {

    private final DateService dateService;

    @PutMapping
    public CreateDateResponse createDate(@RequestBody CreateDateRequest request) {
        return dateService.save(request);
    }
}
