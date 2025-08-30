package com.atcorp.alerts.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    private final Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);

    @Autowired
    MailSenderServiceImpl mailSenderService;

    @KafkaListener(topics = "notification.requests.v1", groupId = "notif-email-cg")
    public void consumeNotification(String message) {
        logger.info("{}", message);
        try {
            mailSenderService.sendMail(message);
        } catch(JsonProcessingException j) {
            logger.error(j.getMessage());
        }
    }
}
