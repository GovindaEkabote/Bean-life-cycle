package com.bean.service;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * EmailService demonstrating multiple lifecycle approaches
 * Implements InitializingBean and DisposableBean interfaces
 * Uses @PostConstruct and @PreDestroy annotations
 * Shows different ways to manage bean lifecycle
 */
@Component("emailService")
public class EmailService  implements InitializingBean, DisposableBean {

    private String smtpHost;
    private int smtpPort;
    private boolean connected = false;
    private LocalDateTime startupTime;

    /**
     * No-arg constructor for Spring
     */
    public EmailService() {
        this.smtpHost = "default.smtp.com";
        this.smtpPort = 25;
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🔨 [STEP 1] Constructor: EmailService        │");
        System.out.println("│  Default SMTP: " + smtpHost + ":" + smtpPort);
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * Constructor with parameters - used by AppConfig
     */
    public EmailService(String smtpHost, int smtpPort) {
        this.smtpHost = smtpHost;
        this.smtpPort = smtpPort;
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🔨 [STEP 1] Constructor: EmailService        │");
        System.out.println("│  SMTP Config: " + smtpHost + ":" + smtpPort);
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * @PostConstruct - Called after dependency injection
     * Step 3 in the lifecycle
     */
    @PostConstruct
    public void init() {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  ⚡ [STEP 3] @PostConstruct: EmailService     │");
        System.out.println("│  Performing post-construct initialization...   │");

        // Simulate connection establishment
        this.connected = true;
        this.startupTime = LocalDateTime.now();

        System.out.println("│  ✅ Connected to: " + smtpHost + ":" + smtpPort);
        System.out.println("│  Started at: " + startupTime);
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * Implementing InitializingBean interface
     * Called after @PostConstruct
     */
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  ⚡ [STEP 4] afterPropertiesSet() called      │");
        System.out.println("│  (InitializingBean interface)                  │");
        System.out.println("│  Validating configuration...                   │");

        // Validation logic
        if (smtpHost == null || smtpHost.isEmpty()) {
            throw new IllegalArgumentException("SMTP host cannot be empty");
        }

        System.out.println("│  ✅ Configuration validated!                   │");
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * Business method
     */
    public String sendEmail(String to, String message) {
        if (!connected) {
            return "❌ Cannot send email - not connected to SMTP server";
        }
        return String.format("📧 Email sent to %s at %s: %s",
                to, LocalDateTime.now(), message);
    }

    /**
     * @PreDestroy - Called before bean destruction
     * Step 5 in the lifecycle
     */
    @PreDestroy
    public void shutdown() {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🗑️ [STEP 5] @PreDestroy: EmailService       │");
        System.out.println("│  Shutting down email service...                │");

        // Simulate cleanup
        this.connected = false;

        System.out.println("│  ✅ Disconnected from SMTP server             │");
        System.out.println("│  Uptime: " + startupTime + " - " + LocalDateTime.now());
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * Implementing DisposableBean interface
     * Called after @PreDestroy
     */
    @Override
    public void destroy() throws Exception {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🗑️ [STEP 6] destroy() called                │");
        System.out.println("│  (DisposableBean interface)                    │");
        System.out.println("│  Final cleanup operations...                   │");

        // Final cleanup
        this.smtpHost = null;
        this.smtpPort = 0;

        System.out.println("│  ✅ All resources released!                    │");
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    public String getStatus() {
        return String.format("EmailService [%s:%d] - %s",
                smtpHost, smtpPort, connected ? "🟢 Connected" : " Disconnected");
    }

    public boolean isConnected() {
        return connected;
    }

    public LocalDateTime getStartupTime() {
        return startupTime;
    }
}
