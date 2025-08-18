package com.example.project1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrOductcontroller {
   @GetMapping("/print-name")
   public String printName(){
       return "PrOductcontroller Hello World!" ;
   }



}
