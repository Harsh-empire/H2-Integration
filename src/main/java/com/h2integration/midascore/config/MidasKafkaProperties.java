package com.h2integration.midascore.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "midas.kafka")
public class MidasKafkaProperties {

    private String topic = "transactions";
    private final Listener listener = new Listener();

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public Listener getListener() {
        return listener;
    }

    public static class Listener {
        private boolean autoStart = false;

        public boolean isAutoStart() {
            return autoStart;
        }

        public void setAutoStart(boolean autoStart) {
            this.autoStart = autoStart;
        }
    }
}
