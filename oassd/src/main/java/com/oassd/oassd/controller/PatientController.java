package com.oassd.oassd.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PatientController {
	
	@RequestMapping("/patientdashboard")
	public String dashboard() {
		return "patientdashboard";
	}}