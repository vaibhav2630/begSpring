package com.LEARNSPRING.FirstApp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping 
public class controller {
    @Autowired 
    alien a;
    @Autowired
    spaceShip s;
    @Autowired 
    planet p;
    @GetMapping("/hello")
    public String[] sayHello() {
        String[] arr=new String[3];

        arr[0]=a.say();
        arr[1]=s.fly();
        arr[2]="Hello, World! chacchiiiiiiiiiiiii********Chaccha";

        return arr;
    }
    @GetMapping ("/planet")
    public String getPlanet(){
        return p.getPlanet();
    }
}
