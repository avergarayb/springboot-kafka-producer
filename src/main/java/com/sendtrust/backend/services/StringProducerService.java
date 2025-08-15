package com.sendtrust.backend.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class StringProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String message) {
        // Envía un mensaje al tópico "str-topic"
        kafkaTemplate.send("str-topic", message).whenComplete((result, ex) -> {
            if (ex != null) {
                // Si ocurre un error al enviar el mensaje, lo registra
                log.error("Error al enviar mensaje: {}", ex.getMessage());
            } else {
                // Si el mensaje se envía correctamente, lo registra
                log.info("Mensaje enviado correctamente: {}", result.getProducerRecord().value());
                log.info("Mensaje enviado correctamente a la partición: {}, offset: {}",
                        result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
            }
        });
    }
}
