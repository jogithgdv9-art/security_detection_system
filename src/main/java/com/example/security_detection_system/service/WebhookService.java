package com.example.security_detection_system.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

@Service
public class WebhookService {

    private final String WEBHOOK_URL = "https://hook.eu1.make.com/03vnj7g01ju7i1aqircey13p1bwdbm5o";

    public void sendAlert(String type, String ip, String email) {

        RestTemplate restTemplate = new RestTemplate();

        String json = "{ \"type\": \"" + type + "\", " +
                "\"ip\": \"" + ip + "\", " +
                "\"email\": \"" + email + "\" }";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> request = new HttpEntity<>(json, headers);

        restTemplate.postForObject(WEBHOOK_URL, request, String.class);
    }
}