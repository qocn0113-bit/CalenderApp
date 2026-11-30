package com.example.date.controller;

import com.example.date.dateDto.*;
import com.example.date.service.DateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DateController {

    private final DateService dateService;

    @PostMapping("/dates")
    public ResponseEntity<CreateDateResponse> createDate(@RequestBody CreateDateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dateService.save(request));
    }

    @GetMapping("/dates/{dateId}")
    public ResponseEntity<GetDateResponse> getOneDate(@PathVariable Long dateId) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.findOne(dateId));
    }

    @GetMapping("/dates")
    public ResponseEntity<List<GetDateResponse>> getAllDate(
            @RequestParam(required = false) String name
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.findAll(name));
    }

    @PutMapping("/dates/{dateId}")
    public ResponseEntity<UpdateDateResponse> updateDate(
            @PathVariable Long dateId,
            @RequestBody UpdateDateRequest request
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.update(dateId, request));
    }

    @DeleteMapping("/dates/{dateId}")
    public ResponseEntity<Void> deleteDate(
            @PathVariable Long dateId,
            @RequestBody DeleteDateRequest request
    ) {
        dateService.delete(dateId, request.getSecret());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
