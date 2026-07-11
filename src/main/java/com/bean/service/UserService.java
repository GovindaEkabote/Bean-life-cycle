package com.bean.service;

/**
 * Service demonstrating Spring Bean Lifecycle with @PostConstruct and @PreDestroy
 * Shows complete lifecycle from instantiation to destruction
 */

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;
@Service("userService")
public class UserService {

    private final String instanceId;
    private String userData;
    private boolean initialized = false;

    @Autowired
    private EmailService emailService;

    /**
     * Constructor - First step in bean lifecycle
     * Called when Spring creates the bean instance
     */
    public UserService() {
        this.instanceId = UUID.randomUUID().toString().substring(0, 8);
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🔨 [STEP 1] Constructor: UserService          │");
        System.out.println("│  Instance ID: " + instanceId);
        System.out.println("│  Class: " + this.getClass().getSimpleName());
        System.out.println("└─────────────────────────────────────────────────┘");
    }
    /**
     * Custom initialization method called after property injection
     * This is Step 3 in the lifecycle (after properties are set)
     */
    @PostConstruct
    public void init() {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  ⚡ [STEP 3] @PostConstruct: UserService      │");
        System.out.println("│  Instance ID: " + instanceId);
        System.out.println("│  Performing initialization...                  │");

        // Simulate initialization logic
        this.userData = "User initialized at: " + LocalDateTime.now();
        this.initialized = true;

        System.out.println("│  ✅ Initialization complete!                   │");
        System.out.println("│  User Data: " + userData);
        System.out.println("└─────────────────────────────────────────────────┘");
    }
    /**
     * Business method demonstrating the service in action
     */
    public String getUserInfo() {
        if (!initialized) {
            return "❌ Service not initialized!";
        }
        return "✅ UserService is ready! (ID: " + instanceId + ") " + userData;
    }

    /**
     * Method using injected dependency
     */
    public String sendUserEmail(String message) {
        if (emailService == null) {
            return "❌ EmailService not injected!";
        }
        return emailService.sendEmail("user@example.com", message);
    }

    /**
     * Cleanup method called when the bean is destroyed
     * This is the final step in the bean lifecycle
     */
    @PreDestroy
    public void destroy() {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🗑️ [STEP 5] @PreDestroy: UserService        │");
        System.out.println("│  Instance ID: " + instanceId);
        System.out.println("│  Cleaning up resources...                      │");

        // Simulate cleanup logic
        this.initialized = false;
        this.userData = null;

        System.out.println("│  ✅ Cleanup complete!                          │");
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * Custom init method - Alternative to @PostConstruct
     * Can be configured in XML or @Bean(initMethod)
     */
    public void customInit() {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🔄 [ALTERNATIVE] customInit() called         │");
        System.out.println("│  This is another way to initialize beans       │");
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * Custom destroy method - Alternative to @PreDestroy
     * Can be configured in XML or @Bean(destroyMethod)
     */
    public void customDestroy() {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🔄 [ALTERNATIVE] customDestroy() called      │");
        System.out.println("│  This is another way to destroy beans         │");
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    public String getInstanceId() {
        return instanceId;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public EmailService getEmailService() {
        return emailService;
    }
}
