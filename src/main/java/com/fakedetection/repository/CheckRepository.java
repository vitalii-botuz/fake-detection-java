package com.fakedetection.repository;

import com.fakedetection.entity.Check;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CheckRepository extends JpaRepository<Check, Integer> {

    List<Check> findByUserId(Integer userId);
}