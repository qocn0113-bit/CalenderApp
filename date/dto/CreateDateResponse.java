package com.example.date.dto;

import lombok.Getter;

@Getter
public class CreateDateResponse {

    private final Long id;
    private final String title;
    private final String content;
    private final String name;
    private final String secret;
    private final String date;
    private final String time;

    public CreateDateResponse(
            Long id, String title, String content, String name, String secret, String date, String time) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.name = name;
        this.secret = secret;
        this.date = date;
        this.time = time;
    }
}
