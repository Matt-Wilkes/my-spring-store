package com.mattwilkes.moshstore;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller //Class should be used as a web controller for receiving traffic
public class HomeController {

    @Value("${spring.application.name}")
    private String appName;


    @RequestMapping("/")
    public String index() {
        System.out.println("appName " + appName);
        return "index.html";
    }

}
