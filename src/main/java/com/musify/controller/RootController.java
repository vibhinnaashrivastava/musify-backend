package com.musify.controller;

import com.musify.util.AppConstant;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(AppConstant.API_HEALTH)
public class RootController {

    @GetMapping(AppConstant.API_HEALTH_CHECK)
    public String healthCheck(){
        return "Heath Status : UP";
    }
}
