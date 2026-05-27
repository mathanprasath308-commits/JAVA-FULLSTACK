package com.eduhub.eduhub_backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    @GetMapping("env")
    String sayhelloworld(){
        return "surprise mfs";
    }
}
