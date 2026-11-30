package com.example.date.commentDto;

import lombok.Getter;

@Getter
public class CreateCommentResponse {

    private final Long id;
    private final String content;
    private final String author;

    public CreateCommentResponse(Long id, String content, String author) {
        this.id = id;
        this.content = content;
        this.author = author;
    }
}
