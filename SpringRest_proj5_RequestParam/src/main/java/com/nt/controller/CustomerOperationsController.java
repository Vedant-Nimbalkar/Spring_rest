package com.nt.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController// ro create rest api
@RequestMapping("/customer-api")//global path
public class CustomerOperationsController {

    @GetMapping("/report")//request path
    public ResponseEntity<String> showReport(
            @RequestParam("cno") int no,
            @RequestParam("cname") String cname) {

        System.out.println(no + "..." + cname);
        return new ResponseEntity<String>(no + "..." + cname, HttpStatus.OK);
    }
}
