package com.teriteri.backend.common.rabbitmq.consumer;


import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 分片消费者
 */
@Component
@Slf4j
public class ChuckConstructor {

    @Autowired
    private RabbitTemplate rabbitTemplate;


}
