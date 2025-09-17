package com.poc.aws_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("aws-demo")
public class AwsDemoController {
    @GetMapping("/test")
    public String awsDemoController(){
        return "AWS Demo Success!";
    }
    @GetMapping("/ebs")
    public String awsEbsTest(){
        return "Congrats! AWS EBS Demo Success!";
    }
}
