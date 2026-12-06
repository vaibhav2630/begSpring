package com.LEARNSPRING.FirstApp1;

import org.springframework.stereotype.Component;

@Component
public class spaceShip {
    public String fly(){
        System.out.println("fly fly");
        return "Flying!";
    }
}
