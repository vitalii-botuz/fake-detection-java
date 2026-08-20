package com.fakedetection.service;

import com.fakedetection.dto.SaveSiteTokenRequest;
import com.fakedetection.entity.SiteToken;
import com.fakedetection.entity.User;
import com.fakedetection.exception.ResourceNotFoundException;
import com.fakedetection.repository.SiteTokenRepository;
import com.fakedetection.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class SiteTokenService {

    private final SiteTokenRepository siteTokenRepository;
    private final UserRepository userRepository;

    public SiteTokenService(
            SiteTokenRepository siteTokenRepository,
            UserRepository userRepository
    ) {
        this.siteTokenRepository = siteTokenRepository;
        this.userRepository = userRepository;
    }

    public boolean saveToken(SaveSiteTokenRequest request) {

        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        SiteToken siteToken =
                siteTokenRepository
                        .findByUserId(request.userId())
                        .orElseGet(SiteToken::new);

        siteToken.setUser(user);
        siteToken.setToken(request.token());

        boolean existed = siteToken.getId() != null;

        siteTokenRepository.save(siteToken);

        return existed;
    }
}