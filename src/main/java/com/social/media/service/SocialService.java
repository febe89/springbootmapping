package com.social.media.service;

import com.social.media.model.SocialUser;
import com.social.media.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {

    private UserRepository userRepository;

    public SocialService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<SocialUser> getUsers() {
        return userRepository.findAll();
    }

    public SocialUser saveUser(SocialUser socialUser) {
        return userRepository.save(socialUser);

    }

    ;
}
