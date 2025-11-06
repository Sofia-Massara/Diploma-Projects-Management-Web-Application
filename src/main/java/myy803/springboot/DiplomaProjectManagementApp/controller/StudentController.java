package myy803.springboot.DiplomaProjectManagementApp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import myy803.springboot.DiplomaProjectManagementApp.dao.*;
import myy803.springboot.DiplomaProjectManagementApp.model.Student;
import myy803.springboot.DiplomaProjectManagementApp.model.Subject;
import myy803.springboot.DiplomaProjectManagementApp.model.User;
import myy803.springboot.DiplomaProjectManagementApp.service.ProfessorService;
import myy803.springboot.DiplomaProjectManagementApp.service.StudentService;
import myy803.springboot.DiplomaProjectManagementApp.service.UserService;


@Controller
public class StudentController {
	
	@Autowired
	private ProfessorService professorService;
	
	@Autowired
	private ProfessorDAO professorDAO;
	
	@Autowired
	private StudentDAO studentDAO;
	
	@Autowired
	private StudentService studentService;
	
	@Autowired
	private UserDAO userDAO;
	
	@Autowired
	private SubjectDAO subjectDAO;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	public StudentController(ProfessorService professorService, StudentService studentService, UserDAO userDAO,UserService userService) {
		this.professorService = professorService;
		this.studentService = studentService;
		this.userDAO = userDAO;
		this.userService = userService;
	}

	@RequestMapping("/student/studentMainMenu")
	public String getStudentMainMenu(Model model) {
		return "/student/studentMainMenu";
	}
	
	@RequestMapping("/student/StudentpersonalInformation")
	public String StudentpersonalInformation(@AuthenticationPrincipal UserDetails userDetails, Model model, @ModelAttribute("name") String name,@RequestParam(name="avgGrade", required=false) Double avgGrade,@RequestParam(name="yearOfStudies", required=false) Integer yearOfStudies,@RequestParam(name="remainingCourses", required=false) Integer remainingCourses) {
		Optional<User> user = userDAO.findByUsername(userDetails.getUsername());
		int id = user.get().getId();
		Student profile = studentService.retrieveProfile(id);
		model.addAttribute("student",profile);
		if(!name.isEmpty()) {
			profile.setName(name);
			if(profile != null) {
				if(yearOfStudies != null) {
					profile.setYearStudies(yearOfStudies);
				}
				if(avgGrade != null) {
					profile.setAvgGrade(avgGrade);
				}
				if(remainingCourses != null) {
					profile.setRemainingCourses(remainingCourses);
				}
				studentService.saveProfile(profile);
			}	
		}	
		
		return "/student/StudentpersonalInformation";
	}
	
	@RequestMapping("/student/subjectDetails")
	public String subjectDetails(Model model, @ModelAttribute("title") String title) {
		Subject subject = subjectDAO.findByTitle(title); 	
		model.addAttribute("subject",subject);
		return "/student/subjectDetails";
	}
	
	@RequestMapping("/student/StudentlistOfSubjects")
	public String listOfDiplomaSubjects(Model model) {
		List<Subject> listOfDiplomaSubjects = studentService.listStudentSubjects();
		model.addAttribute("listOfDiplomaSubjects",listOfDiplomaSubjects);
		return "/student/StudentlistOfSubjects";
	}
	
	@RequestMapping("/student/applyToSubject")
	public String ApplyToSubject(@AuthenticationPrincipal UserDetails userDetails,Model model,@ModelAttribute("title") String title) {
		Optional<User> user = userDAO.findByUsername(userDetails.getUsername());
		int id = user.get().getId();
		model.addAttribute("title",title);
		if(!title.isEmpty()) {
			Student student = studentService.retrieveProfile(id);
			if(student.getThesis() == null) {
				studentService.applyToSubject(title,id);
				model.addAttribute("reject", "");
			}
			else
				model.addAttribute("reject", "You already have an assigned subject!");
		}
		return "/student/applyToSubject";
	}
	
}
