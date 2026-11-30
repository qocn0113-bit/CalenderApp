package com.example.date.service;

import com.example.date.commentDto.CreateCommentRequest;
import com.example.date.commentDto.CreateCommentResponse;
import com.example.date.dateDto.GetDateResponse;
import com.example.date.entity.Comment;
import com.example.date.entity.Date;
import com.example.date.repository.CommentRepository;
import com.example.date.repository.DateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final DateRepository dateRepository;
    private final DateService dateService;

    @Transactional
    public CreateCommentResponse save(Long dateId, CreateCommentRequest request) {

        Date date = dateRepository.findById(dateId).orElseThrow(
                () -> new IllegalArgumentException("존재하지 않습니다.")
        );

        long count = commentRepository.countByDateId(dateId);
        if (count >= 10) {
            throw new IllegalArgumentException("개수를 초과했습니다.");
        }

        Comment comment = new Comment(
                date.getId(),
                request.getContent(),
                request.getAuthor(),
                request.getPassword()
        );

        Comment saved = commentRepository.save(comment);
        return new CreateCommentResponse(
                saved.getId(),
                saved.getContent(),
                saved.getAuthor(),
                saved.getCreatedAt(),
                saved.getModifiedAt()
        );

    }

}
