package com.oranium.demoApplication.restcontroller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoClass
{
    @Value("${coach.name}")
    private String coachName;

    @Value("${team.name}")
    private String teamName;

    @GetMapping("/hello")
    public String hello()
    {
        return "Hello World!";
    }

    @GetMapping("/hi")
    public String hi()
    {
        return "Welcome to SB class!";
    }

    @GetMapping("/demo")
    public String demo()
    {
        return "Hello," + " " + coachName + " " + teamName;
    }
}
