package com.LEARNSPRING.FirstApp1;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Component 
public class planet {
    public String getPlanet(){
        System.out.println("mars");
        return "mars";
    }
}
