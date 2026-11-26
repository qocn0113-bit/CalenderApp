package com.example.date.service;

import com.example.date.dto.CreateDateRequest;
import com.example.date.dto.CreateDateResponse;
import com.example.date.entity.Date;
import com.example.date.repository.DateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DateService {

    private final DateRepository dateRepository;


    public CreateDateResponse save(CreateDateRequest request) {
        Date date = new Date(
                request.getTitle(), request.getContent(), request.getName(),
                request.getSecret(), request.getDate(), request.getTime()
        );
        Date savedDate = dateRepository.save(date);
        return new CreateDateResponse(
                savedDate.getId(), savedDate.getTitle(), savedDate.getContent(), savedDate.getName(),
                savedDate.getSecret(), savedDate.getDate(), savedDate.getTime()
        );
    }
}
