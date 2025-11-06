package myy803.springboot.DiplomaProjectManagementApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import myy803.springboot.DiplomaProjectManagementApp.model.*;
import myy803.springboot.DiplomaProjectManagementApp.service.ProfessorService;
import myy803.springboot.DiplomaProjectManagementApp.service.StudentService;
import myy803.springboot.DiplomaProjectManagementApp.service.UserService;

@Controller
public class AuthController {
    @Autowired
    UserService userService;
    
    @Autowired
    ProfessorService professorService;
    
    @Autowired
    StudentService studentService;

    @RequestMapping("/login")
    public String login(){
        return "auth/signin";
    }

    @RequestMapping("/logout")
    public String logout(){
        return "auth/signin";
    }
    @RequestMapping("/register")
    public String register(Model model){
        model.addAttribute("user", new User());
        return "auth/signup";
    }

    @RequestMapping("/save")
    public String registerUser(@ModelAttribute("user") User user, Model model){
       
        if(userService.isUserPresent(user)){
            model.addAttribute("successMessage", "User already registered!");
            return "auth/signin";
        }

        userService.saveUser(user);
        model.addAttribute("successMessage", "User registered successfully!");
        if(user.getRole().getValue().equals("Professor")) {
        	professorService.saveProfile(new Professor(user.getId()));
        }
        else {
        	studentService.saveProfile(new Student(user.getId()));
        }
        

        return "auth/signin";
    }
}