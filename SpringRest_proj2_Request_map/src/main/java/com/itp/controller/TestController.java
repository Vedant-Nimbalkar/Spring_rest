package com.itp.controller;

import com.itp.SpringRestProj2RequestMapApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    private final SpringRestProj2RequestMapApplication springRestProj2RequestMapApplication;

    TestController(SpringRestProj2RequestMapApplication springRestProj2RequestMapApplication) {
        this.springRestProj2RequestMapApplication = springRestProj2RequestMapApplication;
    }

    // endpoint 1
    @GetMapping("/select")
    public ResponseEntity<String> selectOp() {

        String season = "Welcome to Spring REST";

        return new ResponseEntity<String>(season, HttpStatus.OK);
    }
    
    //end posint 2
    @PostMapping("/add")
    public ResponseEntity<String>AddOp()
    {
    	System.out.println("TestController.AddOp()");
    	return new ResponseEntity<String>("post operation", HttpStatus.OK);
    }
    //end point
    @DeleteMapping("/delete")
    public ResponseEntity<String>DeleteOp(){
    	System.out.println("TestController.DeleteOp()");
    	return new ResponseEntity<String>("delete operation", HttpStatus.OK);
    	
    }
    
    
}