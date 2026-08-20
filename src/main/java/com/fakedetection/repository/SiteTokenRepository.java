package com.fakedetection.repository;

import com.fakedetection.entity.SiteToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SiteTokenRepository
        extends JpaRepository<SiteToken, Integer> {

    Optional<SiteToken> findByUserId(Integer userId);
}