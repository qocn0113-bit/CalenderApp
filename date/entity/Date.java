package com.example.date.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Audited;

@Getter
@Entity
@Audited.Table(name = "dates")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Date {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String content;
    private String name;
    private String secret;
    private String date;
    private String time;

    public Date(String title, String content, String name, String secret, String date, String time) {
        this.title = title;
        this.content = content;
        this.name = name;
        this.secret = secret;
        this.date = date;
        this.time = time;
    }

}
