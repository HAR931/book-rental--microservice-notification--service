package com.microservice.notificationservice.service;

import com.microservice.notificationservice.repo.UserPhonenoRepo;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SmsServices {

    private final TwilioConfig twilioConfig;
    private final UserPhonenoRepo userPhonenoRepo;

    @KafkaListener(topics = "book-added",groupId = "book-service-group")
    public void sendSMS(String messageBody) {
        List<String> phoneNo = userPhonenoRepo.findAllPhoneNumbers();
        for (String ph : phoneNo) {
            try {
                Message message = Message.creator(
                        new PhoneNumber("+91" + ph),
                        new PhoneNumber(twilioConfig.getTwilioPhoneNumber()),
                        messageBody
                ).create();

                System.out.println("SMS sent successfully. SID: " + message.getSid());

            } catch (Exception e) {
                System.err.println("Failed to send SMS: " + e.getMessage());
            }
        }
    }
}


