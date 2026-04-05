package com.duyanh.spring_authentication_jwt_api.repository;

import com.duyanh.spring_authentication_jwt_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
