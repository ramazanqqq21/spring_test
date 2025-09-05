package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    //@Query(value = "SELECT * FROM users WHERE email := email", nativeQuery = true)
    Optional<User> findByEmail(@Param(value = "email") String email);

//    @Query(value = "SELECT u FROM User u WHERE u.email := email")
//    User findByEmail(@Param(value = "email") String email);

//    User findByEmailAndAgeAfterAndBirth(String email, Integer age, LocalDate birth);
}
