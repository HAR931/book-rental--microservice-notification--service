package com.microservice.notificationservice.repo;

import com.microservice.notificationservice.model.UserPhoneno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserPhonenoRepo extends JpaRepository<UserPhoneno,Long> {
    @Query("SELECT u.phoneNo FROM UserPhoneno u")
    List<String> findAllPhoneNumbers();
}
