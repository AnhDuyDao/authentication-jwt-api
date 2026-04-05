package com.duyanh.spring_authentication_jwt_api.controller;

import com.duyanh.spring_authentication_jwt_api.dto.request.UserCreateRequest;
import com.duyanh.spring_authentication_jwt_api.dto.response.UserCreateResponse;
import com.duyanh.spring_authentication_jwt_api.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

//    @PostMapping
//    public UserCreateResponse createUser(@RequestBody UserCreateRequest userCreateRequest) {
//        return userService.createUser(userCreateRequest);
//    }
}
