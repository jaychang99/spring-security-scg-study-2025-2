package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // no UI, just a RESTful API
public class HelloController {

  @GetMapping("")
  public String hello() {
    return "I want to secure this string!";
  }
}
