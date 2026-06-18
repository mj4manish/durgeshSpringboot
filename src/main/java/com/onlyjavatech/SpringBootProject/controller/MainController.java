package com.onlyjavatech.SpringBootProject.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MainController {//    woking on jsp View

    @RequestMapping("/home")
    public String home() {

        System.out.println(" This is home page ");
        return "home";
    }
}
