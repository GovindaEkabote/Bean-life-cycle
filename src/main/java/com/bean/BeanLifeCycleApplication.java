package com.bean;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/*
* 1. Main spring boot application entry point
* 2. @SpringBootApplication is a convenience annotation that adds all of the following:
*    - @Configuration
*    - @EnableAutoConfiguration
*    - @ComponentScan
* */

@SpringBootApplication
public class BeanLifeCycleApplication {

    /*
    *  Application main method - start the spring Ioc Container and load all the beans
    *  - SpringApplication.run(BeanLifeCycleApplication.class, args);
    * */
	public static void main(String[] args) {

        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║     SPRING BEAN LIFECYCLE DEMO                    ║");
        System.out.println("║  Starting Spring IoC Container...                 ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");

        // Start the Spring application context
        ConfigurableApplicationContext context = SpringApplication.run(BeanLifeCycleApplication.class, args);

        // Demonstrate bean retrieval and usage
        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║        DEMONSTRATING BEAN USAGE                   ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");

        // Get beans and show they're ready to use
        demonstrateBeans(context);

        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║     APPLICATION READY                             ║");
        System.out.println("║  Access REST APIs at: http://localhost:8080       ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");

        // Register shutdown hook to see @PreDestroy in action
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n╔═══════════════════════════════════════════════════╗");
            System.out.println("║     APPLICATION SHUTTING DOWN...                  ║");
            System.out.println("║  @PreDestroy methods will be called               ║");
            System.out.println("╚═══════════════════════════════════════════════════╝\n");
    }));
}
        // Demonstrates retrieving and using beans from the Spring container
    private static void demonstrateBeans(ConfigurableApplicationContext context) {
        try{
            // Get beans from the container
            System.out.println("Retrieving beans from Spring Container:\n");

            Object userService = context.getBean("userService");
            System.out.println("UserService retrieved: " + userService.getClass().getSimpleName());

            Object emailService = context.getBean("emailService");
            System.out.println("EmailService retrieved: " + emailService.getClass().getSimpleName());

            Object orderService = context.getBean("orderService");
            System.out.println("OrderService retrieved: " + orderService.getClass().getSimpleName());

            // Get prototype bean - each call returns new instance
            Object orderService2 = context.getBean("orderService");
            System.out.println("\nPrototype Demo:");
            System.out.println("   OrderService instance 1: " + orderService);
            System.out.println("   OrderService instance 2: " + orderService2);
            System.out.println("   Are they same? " + (orderService == orderService2 ? "Yes (Singleton)" : "No (Prototype)"));

            // Get bean count
            int beanCount = context.getBeanDefinitionCount();
            System.out.println("\nTotal beans in container: " + beanCount);
        }catch (Exception e) {
            System.err.println(" Error retrieving beans: " + e.getMessage());
        }
    }

}
