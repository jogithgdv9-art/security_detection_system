package com.example.security_detection_system.service;

import org.springframework.stereotype.Service;

@Service
public class AttackDetectionService {

    public String detectAttack(String input) {

        if (input == null) {
            return "Normal";
        }

        String lowerInput = input.toLowerCase();


        if (lowerInput.contains("select") ||
                lowerInput.contains("drop") ||
                lowerInput.contains("union") ||
                lowerInput.contains("' or '1'='1")) {

            return "SQL Injection";
        }


        if (lowerInput.contains("<script>") ||
                lowerInput.contains("</script>") ||
                lowerInput.contains("alert(")) {

            return "XSS Attack";
        }

        return "Normal";
    }
}