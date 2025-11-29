package com.greenbook.springbootdemo.config;

import com.greenbook.springbootdemo.service.Coach;
import com.greenbook.springbootdemo.service.impl.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    // bean id 默认为方法名
    @Bean("mySwimCoach")
    public Coach swimCoach() {
        return new SwimCoach();
    }
}
