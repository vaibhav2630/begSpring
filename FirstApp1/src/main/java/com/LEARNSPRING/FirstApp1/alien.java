package com.LEARNSPRING.FirstApp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Component;


@Component 
public class alien {
    @Autowired 
    spaceShip s;
    public String say(){
        s.fly();
        System.out.println("hello from alien");
        return "Hello from alien!";
    }
}
