package com.itp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itp.model.Actor;
import com.itp.model.Vehicle;

@RestController
@RequestMapping("/details")
public class ActorDetailsController {

  //produce endpoints for accepting actor details in end points
	//request and stores in @RequestBody param
	
	@PostMapping("/register-vehicle")
	public ResponseEntity<String> registerVehicle(@RequestBody Vehicle vehicle)
	{
		System.out.println("ActorDetailsController.registerVehicle()");
		System.out.println(("vehicle details are"+vehicle));
		return new ResponseEntity<String>(vehicle.toString(),HttpStatus.OK);
		
	}
	@PostMapping("/register-actor")
	public ResponseEntity<String> registerActor(@RequestBody Actor actor)
	{
		System.out.println("ActorDetailsController.registerActor()");
		System.out.println(("actor details are"+actor));
		return new ResponseEntity<String>(actor.toString(),HttpStatus.OK);
	}
	

}
