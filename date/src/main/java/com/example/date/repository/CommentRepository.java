package com.example.date.repository;

import com.example.date.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    long countByDateId(Long dateId);

    List<Comment> findAllByDateId(Long dateId);
}
