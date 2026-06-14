package org.example.notificationproject;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableRabbit
@SpringBootApplication
public class NotificationProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationProjectApplication.class, args);
    }

}
