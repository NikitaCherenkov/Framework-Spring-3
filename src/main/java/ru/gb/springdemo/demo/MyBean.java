package ru.gb.springdemo.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class MyBean {

    private static final Logger log = LoggerFactory.getLogger(MyBean.class);

    @Value("${application.issue.max-allowed-books:1}")
    private int myProperty;

    public MyBean(MyService myService) {
        log.info("constructor");
    }

    @Autowired
    public void setMyService(MyService myService) {
        log.info("setter-injection");
    }

    @PostConstruct
    public void postConstruct() {
        log.info("postConstruct");
    }

    @EventListener(DatabaseConnectionSetupEvent.class)
    public void onDatabaseConenctionSetup() {
        log.info("onDatabaseConenctionSetup");
        log.info("property = {}", myProperty);
    }

    @PreDestroy
    public void preDestroy() {
        log.info("preDestroy");
    }
}