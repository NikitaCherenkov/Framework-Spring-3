package ru.gb.springdemo.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class DatabaseConnector {

    private static final Logger log = LoggerFactory.getLogger(DatabaseConnector.class);
    private final ApplicationEventPublisher eventPublisher;

    @Autowired
    public DatabaseConnector(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public String getData() {
        return "data";
    }

    @EventListener(ApplicationReadyEvent.class)
    public void init() throws InterruptedException {
        log.info("подключаемся к бд...");
        Thread.sleep(Duration.ofSeconds(1).toMillis());
        log.info("подключение к БД успешно");

        eventPublisher.publishEvent(new DatabaseConnectionSetupEvent(this));
    }
}