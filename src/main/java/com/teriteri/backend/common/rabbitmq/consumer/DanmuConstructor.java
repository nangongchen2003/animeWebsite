package com.teriteri.backend.common.rabbitmq.consumer;

import com.alibaba.fastjson2.JSON;
import com.teriteri.backend.component.danmu.DanmuWebSocketServer;
import com.teriteri.backend.mapper.DanmuMapper;
import com.teriteri.backend.pojo.Danmu;
import com.teriteri.backend.service.video.VideoStatsService;
import com.teriteri.backend.utils.RedisUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 弹幕消费者
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DanmuConstructor {

    @Autowired
    private DanmuMapper danmuMapper;
    @Autowired
    private VideoStatsService videoStatsService;
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private DanmuWebSocketServer danmuWebSocketServer;


    @RabbitListener(queues = "topic_danmu")
    public void receiveDanmu(String jsonString) {
        try {
            Danmu danmu = JSON.parseObject(jsonString, Danmu.class);
            Integer vid = danmu.getVid();
            danmuMapper.insert(danmu);
            videoStatsService.updateStats(vid, "danmu", true, 1);
            redisUtil.addMember("danmu_idset:" + vid, danmu.getId());   // 加入对应视频的ID集合，以便查询

            // 广播弹幕
            String dmJson = JSON.toJSONString(danmu);
            danmuWebSocketServer.sendMessage(vid.toString(),dmJson);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }


}
