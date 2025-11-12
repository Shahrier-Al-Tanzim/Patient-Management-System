package com.pm.analyticsservice.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import patient.event.PatientEvent;

@Service
public class KafkaConsumer {
    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener (topics="patient", groupId="analytics-service")
    public void consumeEvent(byte[] event) {
        try {
            System.out.printf("Consuming PATIENT event from Kafka...%n");
            PatientEvent patientEvent = PatientEvent.parseFrom(event);
            System.out.printf("Received patient event: [PatientId=%s, Name=%s, Email=%s, EventType=%s]%n",
                    patientEvent.getPatientId(),
                    patientEvent.getName(),
                    patientEvent.getEmail(),
                    patientEvent.getEventType()
            );
            // perform any business related  to analytics
            log.info("Received patient event: [PatientId={}, Name={}, Email={}, EventType={}]",
                    patientEvent.getPatientId(),
                    patientEvent.getName(),
                    patientEvent.getEmail(),
                    patientEvent.getEventType()
            );
        } catch (InvalidProtocolBufferException e) {
            log.error("Error deserializing event {}", e.getMessage());
        }
    }
}
