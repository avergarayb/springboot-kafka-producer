package com.sendtrust.backend.config;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

import java.util.HashMap;

@Configuration
public class KafkaAdminConfig {

    @Autowired
    private KafkaProperties kafkaProperties; // Propiedades configuradas en application.yml (como bootstrap servers)

    @Bean
    public KafkaAdmin kafkaAdmin() {
        // Crea un bean KafkaAdmin necesario para administrar tópicos en Kafka desde Spring
        var configs = new HashMap<String, Object>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaProperties.getBootstrapServers());
        return new KafkaAdmin(configs);
    }

    @Bean
    public KafkaAdmin.NewTopics topics () {
        // Define los tópicos que serán creados automáticamente al iniciar la aplicación
        // En este caso, crea un tópico llamado "str-topic" con 2 particiones y 1 réplica
        return new KafkaAdmin.NewTopics(
                TopicBuilder.name( "str-topic" )
                        .partitions( 2 )
                        .replicas( 1 )
                        .build()
        );
    }

}
