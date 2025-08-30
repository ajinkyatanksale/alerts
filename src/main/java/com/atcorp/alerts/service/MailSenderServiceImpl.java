package com.atcorp.alerts.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MailSenderServiceImpl {
    private final Logger logger = LoggerFactory.getLogger(MailSenderServiceImpl.class);
    public void sendMail(String obj) throws JsonProcessingException {
        JsonNode userInfo = new ObjectMapper().readTree(obj);

        logger.info(userInfo.toPrettyString());

        // This is mock service for sending notifications
    }
}