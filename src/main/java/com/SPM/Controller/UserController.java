package com.SPM.Controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SPM.POJO.UserDetails;

@RestController
public class UserController {
	
	@PostMapping(path=("/addUser"), consumes= {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
	public String addUser(@RequestBody UserDetails userDetails )  {
		
		System.out.println("request recevied for add user :"+ userDetails);
		return "user added...";
		
	}

}
