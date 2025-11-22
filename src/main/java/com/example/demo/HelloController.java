package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController // no UI, just a RESTful API
public class HelloController {

  @GetMapping("")
  public String hello(HttpServletRequest request) {
    return "I want to secure this string! " + request.getSession().getId();
  }
}
