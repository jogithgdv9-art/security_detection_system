package com.example.security_detection_system.service;

import com.example.security_detection_system.model.*;
import com.example.security_detection_system.repository.*;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttackEventService {

    private final AttackEventRepository attackRepository;
    private final RequestLogRepository logRepository;
    private final GeminiService geminiService;
    private final ResponseActionRepository actionRepository;
    private final SystemLogRepository systemLogRepository;

    private final AttackTypeRepository attackTypeRepository;
    private final ApplicationRepository applicationRepository;
    private final DetectionEngineRepository detectionEngineRepository;

    public AttackEventService(AttackEventRepository attackRepository,
                              RequestLogRepository logRepository,
                              GeminiService geminiService,
                              ResponseActionRepository actionRepository,
                              SystemLogRepository systemLogRepository,
                              AttackTypeRepository attackTypeRepository,
                              ApplicationRepository applicationRepository,
                              DetectionEngineRepository detectionEngineRepository) {

        this.attackRepository = attackRepository;
        this.logRepository = logRepository;
        this.geminiService = geminiService;
        this.actionRepository = actionRepository;
        this.systemLogRepository = systemLogRepository;
        this.attackTypeRepository = attackTypeRepository;
        this.applicationRepository = applicationRepository;
        this.detectionEngineRepository = detectionEngineRepository;
    }

    public AttackEvent saveAttack(AttackEvent attack) {

        String result = geminiService.detectAttack(attack.getAttackType());
        attack.setStatus(result);

        RequestLog log = new RequestLog();
        log.setIpAddress(attack.getSourceIp());
        log.setRequestData(attack.getAttackType());
        logRepository.save(log);

        AttackEvent saved = attackRepository.save(attack);

        String action = "NONE";

        if ("SQL Injection".equals(result)) {
            action = "BLOCK IP";
        } else if ("XSS Attack".equals(result)) {
            action = "SEND ALERT";
        }

        ResponseAction responseAction = new ResponseAction();
        responseAction.setActionType(action);
        responseAction.setDescription("Action for " + result);
        responseAction.setExecutedBy("SYSTEM");
        actionRepository.save(responseAction);

        SystemLog sysLog = new SystemLog();
        sysLog.setMessage("Attack detected: " + result);
        sysLog.setLevel("INFO");
        sysLog.setLogTime(LocalDateTime.now());
        systemLogRepository.save(sysLog);

        AttackType type = new AttackType();
        type.setAttackName(result);
        type.setDescription("Detected attack: " + result);
        type.setSeverity("HIGH");
        attackTypeRepository.save(type);

        Application app = new Application();
        app.setAppName("Security Detection System");
        app.setDescription("Cyber attack detection system");
        app.setOwner("Admin");
        applicationRepository.save(app);

        DetectionEngine engine = new DetectionEngine();
        engine.setEngineName("Gemini AI");
        engine.setStatus("ACTIVE");
        engine.setVersion("1.0");
        detectionEngineRepository.save(engine);

        return saved;
    }

    public List<AttackEvent> getAllAttacks() {
        return attackRepository.findAll();
    }
}