package com.example.date.dto;

import lombok.Getter;

@Getter
public class CreateDateRequest {

    private String title;
    private String content;
    private String name;
    private String secret;
    private String date;
    private String time;
}
