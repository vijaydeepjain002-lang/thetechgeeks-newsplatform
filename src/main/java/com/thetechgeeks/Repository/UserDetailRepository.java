package com.thetechgeeks.Repository;

import com.thetechgeeks.Entitiy.UserDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDetailRepository extends JpaRepository<UserDetail, Integer> {
    Optional<UserDetail> findByEmail(String email);
    Optional<UserDetail> findByUsername(String username);
}