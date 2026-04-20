package cn.itcast.demook.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// 必须加这个注解，Spring Boot 才会把它当成控制器
@RestController
public class Hello {

    // 这里用 @GetMapping 更直观，也可以用 @RequestMapping
    @GetMapping("/hello")
    public String hello(){
        return "hello,world";
    }

}
