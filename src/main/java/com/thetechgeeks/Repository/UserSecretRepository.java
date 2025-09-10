package com.thetechgeeks.Repository;

import com.thetechgeeks.Entitiy.UserSecret;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserSecretRepository extends JpaRepository<UserSecret, Integer> {
}
