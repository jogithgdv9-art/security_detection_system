package com.example.security_detection_system.service;

import com.example.security_detection_system.model.SecurityRule;
import com.example.security_detection_system.repository.SecurityRuleRepository;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String API_KEY;

    private final SecurityRuleRepository ruleRepository;

    public GeminiService(SecurityRuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
    }

    public String detectAttack(String input) {

        OkHttpClient client = new OkHttpClient();

        String prompt = "Classify as SQL Injection, XSS, or Normal. Input: " + input;

        String json = "{ \"contents\": [ { \"parts\": [ { \"text\": \"" + prompt + "\" } ] } ] }";

        RequestBody body = RequestBody.create(json, MediaType.get("application/json"));

        Request request = new Request.Builder()
                .url("https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + API_KEY)
                .post(body)
                .build();

        try {
            Response response = client.newCall(request).execute();
            String responseBody = response.body().string();

            System.out.println("Gemini Response: " + responseBody);

            String lower = responseBody.toLowerCase();

            if (lower.contains("sql")) return "SQL Injection";
            if (lower.contains("xss")) return "XSS Attack";

        } catch (IOException e) {
            e.printStackTrace();
        }

        // 🔥 DB RULE FALLBACK
        List<SecurityRule> rules = ruleRepository.findAll();

        for (SecurityRule rule : rules) {
            if (rule.getStatus().equalsIgnoreCase("ACTIVE")) {
                if (input.toLowerCase().contains(rule.getRuleName().toLowerCase())) {
                    return rule.getRuleType();
                }
            }
        }

        return "Normal";
    }
}