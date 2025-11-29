package com.greenbook.springbootdemo.rest;

import com.greenbook.springbootdemo.service.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    private Coach coach;
    //private Coach anotherCoach;

    // 依赖注入方式1: 字段注入
    /*@Autowired
    private Coach coach;*/

    // 依赖注入方式2: Setter注入
    /*@Autowired
    public setCoach(Coach theCoach) {
        coach = theCoach;
    }*/

    // 依赖注入方式3: 构造器注入（推荐）
    @Autowired
    public FunRestController(@Qualifier("mySwimCoach") Coach coach/*,
                             @Qualifier("cricketCoach") Coach anotherCoach*/) {
        System.out.println("In constructor: " + getClass().getSimpleName());
        this.coach = coach;
        //this.anotherCoach = anotherCoach;
    }

    /*@GetMapping("/check")
    public String check() {
        return "Comparing beans: coach == anotherCoach: " + (coach == anotherCoach);
    }*/

    @GetMapping("/workout")
    public String getDailyWorkout() {
        return coach.getDailyWorkout();
    }
}
