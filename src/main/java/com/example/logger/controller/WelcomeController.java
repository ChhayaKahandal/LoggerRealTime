package com.example.logger.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class WelcomeController
{
	
	
		private static Logger logger=LoggerFactory.getLogger(WelcomeController.class);
		@GetMapping("/welcome")
		public String Welcome()
		
		{
			String naentry="test1";
			logger.info("this is entry point{}"+naentry);
			//write logic here
			String name1="test";
			logger.info("this is exit point{}"+name1);
			return "Welcome to BikkadIt..!!";
		}

	}



