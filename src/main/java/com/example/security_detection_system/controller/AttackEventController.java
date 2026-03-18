package com.example.security_detection_system.controller;

import com.example.security_detection_system.model.AttackEvent;
import com.example.security_detection_system.model.User;
import com.example.security_detection_system.repository.UserRepository;
import com.example.security_detection_system.service.AttackEventService;
import com.example.security_detection_system.service.WebhookService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attacks")
public class AttackEventController {

    private final AttackEventService service;
    private final WebhookService webhookService;
    private final UserRepository userRepository;

    public AttackEventController(AttackEventService service,
                                 WebhookService webhookService,
                                 UserRepository userRepository) {
        this.service = service;
        this.webhookService = webhookService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public AttackEvent createAttack(@RequestBody AttackEvent attack) {

        AttackEvent saved = service.saveAttack(attack);

        // 🔥 dynamic user
        User user = userRepository.findByUsername(attack.getUsername());

        webhookService.sendAlert(
                saved.getStatus(),
                attack.getSourceIp(),
                user.getEmail()
        );

        return saved;
    }

    @GetMapping
    public List<AttackEvent> getAllAttacks() {
        return service.getAllAttacks();
    }
}