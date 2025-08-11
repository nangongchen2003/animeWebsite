package com.teriteri.backend.common.config;

import com.teriteri.backend.common.properties.ThreadPoolProperties;
import com.teriteri.backend.common.thread.ThreadPoolManager;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
/**
 * 自动装配线程池类
 */
public class ThreadPoolConfig {

    //引用配置信息
    private final ThreadPoolProperties threadPoolProperties;

    @Bean
    //实例化线程池封装类，并通过bean注解注入到容器中
    public ThreadPoolManager threadPoolManager() {
        return new ThreadPoolManager(
                threadPoolProperties.getCorePoolSize(),
                threadPoolProperties.getMaxPoolSize(),
                threadPoolProperties.getQueueCapacity(),
                threadPoolProperties.getKeepAliveSeconds(),
                threadPoolProperties.getThreadNamePrefix()
        );
    }
}
