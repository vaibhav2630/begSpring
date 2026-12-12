package com.LEARNSPRING.FirstApp1;

import org.springframework.stereotype.Component;
@Component
public class rocket implements flyable {
    public String fly() {
        System.out.println("Rocket is flying!");
        return "Rocket is flying!";
    }
    
}
