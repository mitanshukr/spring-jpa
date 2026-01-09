package org.example.repositories;

import jakarta.persistence.LockModeType;
import org.example.entities.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserDetails, Long> {
    @Query("Select firstName FROM UserDetails WHERE id= :id")
    @Lock(LockModeType.)
    Optional<String> findFirstnameById(@Param("id") long id);
}
