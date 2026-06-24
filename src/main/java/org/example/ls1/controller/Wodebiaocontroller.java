package org.example.ls1.controller;

import org.example.ls1.pojo.Wodebiao;
import org.example.ls1.service.WodebiaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Wodebiaocontroller {
    @Autowired
    WodebiaoService userService;
    @GetMapping("/select")
    public Wodebiao select(@RequestParam String id){
        return userService.getById(id);

    }

}
