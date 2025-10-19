package com.dada.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/mycontroller")
public class HomeController 
{
	@RequestMapping("/msg")
	@ResponseBody
	public String wish()
	{
		return "Welcome to spring boot classes";
	}
}
