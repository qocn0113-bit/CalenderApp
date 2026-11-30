package com.example.date.controller;

import com.example.date.commentDto.CreateCommentRequest;
import com.example.date.commentDto.CreateCommentResponse;
import com.example.date.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("dates/{dateId}/comments")
    public ResponseEntity<CreateCommentResponse> createComment(
            @PathVariable Long dateId,
            @RequestBody CreateCommentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.save(dateId, request));
    }

}
