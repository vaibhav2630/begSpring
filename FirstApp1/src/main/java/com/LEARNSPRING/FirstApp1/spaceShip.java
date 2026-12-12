package com.LEARNSPRING.FirstApp1;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
@Component
public class spaceShip implements flyable {
    public String fly(){
        System.out.println("fly fly");
        return "Flying!";
    }
}
