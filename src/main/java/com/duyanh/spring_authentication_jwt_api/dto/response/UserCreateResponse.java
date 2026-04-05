package com.duyanh.spring_authentication_jwt_api.dto.response;

import lombok.Builder;
import lombok.Setter;

@Setter
@Builder
public class UserCreateResponse {
    private String email;
    private String role;
}
