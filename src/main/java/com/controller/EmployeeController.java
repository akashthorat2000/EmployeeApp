package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.bean.Employee;

@Controller
public class EmployeeController {

	@RequestMapping("/")
	public String welcomeEmployeeForm() {
		return "welcome";
	}
	
	@RequestMapping(value = "/open", method = RequestMethod.GET)
	public String openEmployeeForm(Model model) {
		
		Employee employee = new Employee();
		model.addAttribute("emp", employee);
		return "employeeform";
	}
	
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public String saveEmployeeForm(@ModelAttribute("emp") Employee employee) {
		return "display";
	}
}
