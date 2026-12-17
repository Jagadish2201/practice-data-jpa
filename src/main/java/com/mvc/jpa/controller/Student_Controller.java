package com.mvc.jpa.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.mvc.jpa.entity.Student;
import com.mvc.jpa.service.StudentService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/main")
public class Student_Controller {

	@Autowired
	StudentService service ;
	
	@RequestMapping("/form")
	public String form() {
		return"sutdent_form";
	}
	@RequestMapping("/home")
	public String home() {
		return "home";
	}
	@RequestMapping(value="/stu_registration")
	public String register(@ModelAttribute Student student,Model model) {
		 System.out.println("ID     : " + student.getId());
		    System.out.println("NAME   : " + student.getName());
		    System.out.println("BRANCH : " + student.getBranch());
		    System.out.println("AGE    : " + student.getAge());
		    
		Student stu = service.insert(student);
		if(stu != null) {
			model.addAttribute("message","Data Inserted Succefully..");
			return"insertAll_Success";
		}
		else {
			model.addAttribute("message","Data is not Inserted Succefully..");
			return"insertAll_UnSuccess";
		}
	}
	
	@RequestMapping(value="/stu_fetch_by_id")
	public String fetchById(HttpServletRequest req,Model model) {
		int id= Integer.parseInt(req.getParameter("id"));
		Optional<Student> optional = service.fetchById(id);
		
		if(optional != null) {
			Student stu=optional.get();
			model.addAttribute("student",stu);
			 return"fetchId_Success";
		}
		else {
			 model.addAttribute("id",id);
			 return"fetchId_UnSuccess";
		}
		
	}
	
	@RequestMapping(value="/fetch_all")
	public String fetchAll(Model model) {
		List<Student> list = service.fetchAll();
		model.addAttribute("list",list);
		return "fetchAll";
		
	}
	@RequestMapping(value="/delete_all")
	public String deleteAll(Model model) {
		service.deleteAll();
		model.addAttribute("message","All the Data Deleted Successefully ");
		return "delete";
		
	}
}
