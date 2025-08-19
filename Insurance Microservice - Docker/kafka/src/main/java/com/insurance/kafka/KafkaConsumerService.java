package com.insurance.kafka;

import com.insurance.policy.dto.PolicyResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = "insurance-microservice1",groupId = "notification-kafka-group")
    public void listen(PolicyResponse policyResponse) {
        log.info("Received policy response");
        log.info(String.valueOf(policyResponse));
    }
}
