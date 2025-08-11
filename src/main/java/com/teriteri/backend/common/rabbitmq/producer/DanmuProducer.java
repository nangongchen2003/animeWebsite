package com.teriteri.backend.common.rabbitmq.producer;


import com.alibaba.fastjson2.JSON;
import com.teriteri.backend.pojo.Danmu;
import lombok.RequiredArgsConstructor;
import org.codehaus.jettison.json.JSONObject;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * 弹幕生产者
 */
@Component
@RequiredArgsConstructor
public class DanmuProducer {

    private final RabbitTemplate rabbitTemplate;

    public void sendDanmu(Danmu danmu){
        String jsonString = JSON.toJSONString(danmu);
        rabbitTemplate.convertAndSend(
                "danmuExchange",
                "topic.danmu",
                jsonString);
    }
}
