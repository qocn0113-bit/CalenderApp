package com.example.date.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "comments")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Comment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long dateId;
    private String content;
    private String author;
    private String password;

    public Comment(Long dateId, String content, String author, String password) {
        this.dateId = dateId;
        this.content = content;
        this.author = author;
        this.password = password;
    }
}
