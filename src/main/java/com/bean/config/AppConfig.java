package com.bean.config;

import com.bean.service.EmailService;
import com.bean.service.OrderService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;

/*
*  Configuration class for defining beans with custom lifecycle methods
*  Demonstrates different ways to configure Spring beans
* */
@Configuration
public class AppConfig {
    /**
     * Defines an EmailService bean with custom init and destroy methods
     * Shows how to configure lifecycle methods in Java configuration
     */
    @Bean(name = "emailService")
    @Lazy(false)  // Eager initialization (default)
    public EmailService emailService() {
        System.out.println("📌 AppConfig: Creating EmailService bean");
        return new EmailService("smtp.example.com", 587);
    }
    /**
     * Defines an OrderService bean with prototype scope
     * Each request creates a new instance
     */
    @Bean(name = "orderService")
    @Scope("prototype")
    public OrderService orderService() {
        System.out.println("📌 AppConfig: Creating OrderService bean (PROTOTYPE)");
        return new OrderService();
    }

    /**
     * Alternative bean definition showing init/destroy methods in XML style
     * Uncomment to see alternative configuration
     */
    /*
    @Bean(name = "customBean", initMethod = "customInit", destroyMethod = "customDestroy")
    public CustomBean customBean() {
        return new CustomBean();
    }
    */
}
