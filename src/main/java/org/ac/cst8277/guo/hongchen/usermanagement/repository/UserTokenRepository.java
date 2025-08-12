package org.ac.cst8277.guo.hongchen.usermanagement.repository;

import org.ac.cst8277.guo.hongchen.usermanagement.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface UserTokenRepository extends JpaRepository<UserToken, Long> {
    
    @Query("SELECT ut FROM UserToken ut WHERE ut.token = :token")
    Optional<UserToken> findByToken(@Param("token") String token);

    @Query("SELECT ut FROM UserToken ut WHERE ut.token = :token AND ut.expiresAt > :currentTime")
    Optional<UserToken> findByTokenAndExpiresAtAfter(@Param("token") String token, @Param("currentTime") LocalDateTime currentTime);
}