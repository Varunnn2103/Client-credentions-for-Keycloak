package com.server;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataContoller {

    @GetMapping("/data")
    public String data(){
        return "Hello from resource server";
    }
}
