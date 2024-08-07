package com.example.demo2;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "demo1", url = "http://192.168.1.10:8081")
public interface FeignService {
    @GetMapping("/hello")
    public String sayHello();
}
