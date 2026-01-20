package com.microservice.notificationservice.service;

import com.microservice.notificationservice.model.UserPhoneno;
import com.microservice.notificationservice.repo.UserPhonenoRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DataAdd {

    private final UserPhonenoRepo userPhonenoRepo;

    @KafkaListener(topics = "user-registered", groupId = "notification-group")
    public void consume(String phoneNumber) {
        UserPhoneno userPhoneno=new UserPhoneno();
        userPhoneno.setPhoneNo(phoneNumber);

        System.out.println("Phone number saved: " + phoneNumber);
        userPhonenoRepo.save(userPhoneno);

        System.out.println("Phone number saved: " + phoneNumber);
    }
}
