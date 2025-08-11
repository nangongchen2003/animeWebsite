package com.teriteri.backend.common.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    /**
     * 声明弹幕队列
     */
    private static final String DANMU_TOPIC = "topic_danmu";
    /**
     * 声明分片队列
     */
    private static final String CHUCK_TOPIC = "topic_chuck";
    /**
     * 声明弹幕交换机
     */
    private static final String DANMU_EXCHANGE = "danmuExchange";
    /**
     * 声明分片交换机
     */
    private static final String CHUCK_EXCHANGE = "chuckExchange";

    /**
     * @return 弹幕队列
     */
    @Bean
    public Queue queueDanmu() {
        return new Queue(DANMU_TOPIC,true);
    }

    /**
     * @return 分片队列
     */
    @Bean
    public Queue queueChuck() {
        return new Queue(CHUCK_TOPIC,true);
    }
    /**
     * @return 弹幕交换机
     */
    @Bean
    TopicExchange danmuExchange() {
        return new TopicExchange(DANMU_EXCHANGE);
    }

    /**
     * @return 分片交换机
     */
    @Bean
    TopicExchange chuckExchange() {
        return new TopicExchange(CHUCK_EXCHANGE);
    }

    /**
     * 将队列绑定到交换机，并设置该路由为topic.danmu
     * @param queueDanmu 弹幕队列
     * @param danmuExchange   交换机
     * @return 队列和交换机绑定
     */
    @Bean
    Binding bindingExchangeEmail(Queue queueDanmu, TopicExchange danmuExchange) {
        return BindingBuilder.bind(queueDanmu).to(danmuExchange).with("topic.danmu");
    }

    /**
     * 将队列绑定到交换机，并设置该路由为topic.chuck
     * @param queueChuck 分片队列
     * @param chuckExchange 交换机
     * @return 队列和交换机绑定
     */
    @Bean
    Binding bindingExchangeSms(Queue queueChuck, TopicExchange chuckExchange) {
        return BindingBuilder.bind(queueChuck).to(chuckExchange).with("topic.chuck");
    }
}
