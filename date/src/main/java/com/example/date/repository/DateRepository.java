package com.example.date.repository;

import com.example.date.entity.Date;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DateRepository extends JpaRepository<Date, Long> {

    List<Date> findAllByName(String name, Sort sort);
    List<Date> findAll(Sort sort);
    List<Date> name(String name);
}
