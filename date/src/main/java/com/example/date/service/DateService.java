package com.example.date.service;

import com.example.date.dateDto.*;
import com.example.date.entity.Date;
import com.example.date.repository.DateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DateService {

    private final DateRepository dateRepository;

    @Transactional
    public CreateDateResponse save(CreateDateRequest request) {
        Date date = new Date(
                request.getTitle(),
                request.getContent(),
                request.getName(),
                request.getSecret()
        );
        Date savedDate = dateRepository.save(date);
        return new CreateDateResponse(
                savedDate.getId(),
                savedDate.getTitle(),
                savedDate.getContent(),
                savedDate.getName(),
                savedDate.getCreatedAt(),
                savedDate.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public GetDateResponse findOne(Long dateId) {
        Date date = dateRepository.findById(dateId).orElseThrow(
                () -> new IllegalArgumentException("존재하지 않습니다.")
        );
        return new GetDateResponse(
                date.getId(),
                date.getTitle(),
                date.getContent(),
                date.getName(),
                date.getCreatedAt(),
                date.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<GetDateResponse> findAll(String name) {
        Sort sort = Sort.by(Sort.Direction.DESC, "modifiedAt");
        if (name == null || name.isBlank()) {
            List<Date> all = dateRepository.findAll(sort);

            List<GetDateResponse> dtos = new ArrayList<>();
            for (Date date : all) {
                GetDateResponse response = new GetDateResponse(
                        date.getId(),
                        date.getTitle(),
                        date.getContent(),
                        date.getName(),
                        date.getCreatedAt(),
                        date.getModifiedAt()
                );
                dtos.add(response);
            }
            return dtos;
        } else {
            List<Date> names = dateRepository.findAllByName(name, sort);
            if (names.isEmpty()) {
                throw new IllegalArgumentException("존재하지 않습니다.");
            }
            List<GetDateResponse> dtos = new ArrayList<>();
            for (Date date : names) {
               GetDateResponse response = new GetDateResponse(
                       date.getId(),
                       date.getTitle(),
                       date.getContent(),
                       date.getName(),
                       date.getCreatedAt(),
                       date.getModifiedAt()
               );
               dtos.add(response);
            }
            return dtos;
        }

    }

    @Transactional
    public UpdateDateResponse update(Long dateId, UpdateDateRequest request) {
        Date date = dateRepository.findById(dateId).orElseThrow(
                () -> new IllegalArgumentException("존재하지 않습니다.")
        );

        if(!date.getSecret().equals(request.getSecret())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        if(request.getTitle() != null) {
            date.updateTitle(request.getTitle());
        }

        if(request.getName() != null) {
            date.updateName(request.getName());
        }

        return new UpdateDateResponse(
                date.getId(),
                date.getTitle(),
                date.getContent(),
                date.getName(),
                date.getCreatedAt(),
                date.getModifiedAt()
        );

    }

    public void delete(Long dateId, String secret) {
        Date date = dateRepository.findById(dateId).orElseThrow(
                () -> new IllegalArgumentException("존재하지 않습니다.")
        );
        if(!date.getSecret().equals(secret)) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }
        dateRepository.deleteById(dateId);
    }
}
