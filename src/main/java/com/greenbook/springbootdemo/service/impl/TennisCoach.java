package com.greenbook.springbootdemo.service.impl;

import com.greenbook.springbootdemo.service.Coach;
import org.springframework.stereotype.Component;

@Component
public class TennisCoach implements Coach {

    public TennisCoach() {
        System.out.println("In constructor: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Practice your tennis skills for 1 hour.";
    }
}
