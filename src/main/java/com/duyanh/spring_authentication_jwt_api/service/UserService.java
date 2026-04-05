package com.duyanh.spring_authentication_jwt_api.service;

import com.duyanh.spring_authentication_jwt_api.dto.request.UserCreateRequest;
import com.duyanh.spring_authentication_jwt_api.dto.response.UserCreateResponse;
import com.duyanh.spring_authentication_jwt_api.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

//    public UserCreateResponse createUser(UserCreateRequest userCreateRequest) {
//
//    }
}
