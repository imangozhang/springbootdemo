package com.greenbook.springbootdemo.service.impl;

import com.greenbook.springbootdemo.service.Coach;

public class SwimCoach implements Coach {

    public SwimCoach() {
        System.out.println("In constructor: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Swim for 30 minutes!";
    }
}
