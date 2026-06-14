package org.example.notificationproject.listener;

import lombok.extern.slf4j.Slf4j;
import org.example.notificationproject.dto.OrderEventDto;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class NotificationListener {
    @RabbitListener(queues = "order.queue")
    public void receive(OrderEventDto event){
        log.info("Received Order Event {}", event);
        System.out.println("Received Order Event " + event);
    }
}
