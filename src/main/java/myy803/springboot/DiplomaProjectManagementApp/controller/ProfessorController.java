package myy803.springboot.DiplomaProjectManagementApp.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import myy803.springboot.DiplomaProjectManagementApp.dao.StudentDAO;
import myy803.springboot.DiplomaProjectManagementApp.dao.SubjectDAO;
import myy803.springboot.DiplomaProjectManagementApp.dao.ThesisDAO;
import myy803.springboot.DiplomaProjectManagementApp.dao.UserDAO;
import myy803.springboot.DiplomaProjectManagementApp.model.*;
import myy803.springboot.DiplomaProjectManagementApp.service.*;

@Controller
public class ProfessorController {
	@Autowired
	private ProfessorService professorService;
	
	@Autowired
	private UserDAO userDAO;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private StudentDAO studentDAO;
	
	@Autowired
	private SubjectDAO subjectDAO;
	
	@Autowired
	private ThesisDAO thesisDAO;
	
	private List<Application> chooseApplicant;
	private BestApplicantStrategyFactory strategyFactory = new BestApplicantStrategyFactory();
	private String	subjectAppl;
	private Double thresh1;
	private Integer thresh2;
	private List<Application> listOfApplications = new ArrayList<Application>();
	
	@RequestMapping("/professor/professorMainMenu")
	public String getProfessorMainMenu(Model model) {
		return "/professor/professorMainMenu";
	}
	
	@RequestMapping("/professor/listOfSubjects")
	public String listOfSubjects(@AuthenticationPrincipal UserDetails userDetails, Model model) {
		Optional<User> user = userDAO.findByUsername(userDetails.getUsername());
		int id = user.get().getId();
		List<Subject> listOfSubjects = professorService.listProfessorSubjects(professorService.retrieveProfile(id));
		model.addAttribute("listOfSubjects",listOfSubjects);
		return "/professor/listOfSubjects";
	}
	
	@RequestMapping("/professor/addSubject")
	public String addSubject(@AuthenticationPrincipal UserDetails userDetails, Model model, @ModelAttribute("subject") Subject subject) {
		Optional<User> user = userDAO.findByUsername(userDetails.getUsername());
		int id = user.get().getId();
		subject.setProfessor(professorService.retrieveProfile(id));
		if(subject.getTitle() != null) {
			professorService.addSubject(id, subject);
			subject = null;
		}
		return "/professor/addSubject";
	}
	@RequestMapping("/professor/personalInformation")
	public String personalInformation(@AuthenticationPrincipal UserDetails userDetails, Model model, @ModelAttribute("name") String name, @ModelAttribute("speciality") String spec) {
		Optional<User> user = userDAO.findByUsername(userDetails.getUsername());
		int id = user.get().getId();
		Professor profile = professorService.retrieveProfile(id);
		model.addAttribute("professor",profile);
		if(!name.isEmpty()) {
			profile.setName(name);
		}
		if(!spec.isEmpty()) {
			profile.setSpeciality(spec);
		}
		professorService.saveProfile(profile);
		return "/professor/personalInformation";
	}
	
	@Transactional
    @RequestMapping("/professor/deleteSubject")
    public String deleteSubject(@ModelAttribute("title") String title) {
        professorService.removeSubject(title);
        return "/professor/deleteSubject";
    }
	
	@RequestMapping("/professor/listApplications")
	public String listApplications(@AuthenticationPrincipal UserDetails userDetails, Model model, @ModelAttribute("subject") String subject, @RequestParam(name="th1", required = false) Double th1, @RequestParam(name="th2", required = false) Integer th2) {
		Optional<User> user = userDAO.findByUsername(userDetails.getUsername());
		int id = user.get().getId();
		if(!subject.isEmpty()) {
			listOfApplications = professorService.listApplications(subject ,professorService.retrieveProfile(id));
			chooseApplicant = listOfApplications;
			subjectAppl = subject;
		}
		if(th1 != null && th2 != null) {
			thresh1 = th1;
			thresh2 = th2;
		}
		model.addAttribute("listOfApplications",listOfApplications);
		
		return "/professor/listApplications";
	}
	
	@Transactional
	@RequestMapping("/professor/chooseRandomApplication")
	public String chooseRandomApplication(@AuthenticationPrincipal UserDetails userDetails, Model model) {
		if(chooseApplicant != null || !chooseApplicant.isEmpty()) {
			BestApplicantStrategy randStrat = strategyFactory.createStrategy("random");
			Student student = randStrat.findBestApplicant(chooseApplicant, null, null);
			professorService.assignSubject(subjectAppl, student);
			model.addAttribute("student",student);
			subjectAppl = null;
			chooseApplicant = new ArrayList<Application>();
			listOfApplications = new ArrayList<Application>();
		}
		return "/professor/randomApplication";
	}
	
	@Transactional
	@RequestMapping("/professor/chooseBestAvgApplication")
	public String chooseBestAvgApplication(@AuthenticationPrincipal UserDetails userDetails, Model model) {
		if(!chooseApplicant.isEmpty()) {
			BestApplicantStrategy bestAvg = strategyFactory.createStrategy("bestAverageCourses");
			Student student = bestAvg.findBestApplicant(chooseApplicant, null, null);
			professorService.assignSubject(subjectAppl, student);
			model.addAttribute("student",student);
			subjectAppl = null;
			chooseApplicant = new ArrayList<Application>();
			listOfApplications = new ArrayList<Application>();
		}
		return "/professor/BestAvgApplication";
	}
	
	@Transactional
	@RequestMapping("/professor/chooseFewestCoursesApplication")
	public String chooseFewestCoursesApplication(@AuthenticationPrincipal UserDetails userDetails, Model model) {
		if(!chooseApplicant.isEmpty()) {
			BestApplicantStrategy fewest = strategyFactory.createStrategy("remainingCourses");
			Student student = fewest.findBestApplicant(chooseApplicant, null, null);
			professorService.assignSubject(subjectAppl, student);
			model.addAttribute("student",student);
			subjectAppl = null;
			chooseApplicant = new ArrayList<Application>();
			listOfApplications = new ArrayList<Application>();
		}
		return "/professor/fewestCoursesApplication";
	}
	
	@Transactional
	@RequestMapping("/professor/chooseThresholdApplication")
	public String chooseThresholdApplication(@AuthenticationPrincipal UserDetails userDetails, Model model) {
		if(!chooseApplicant.isEmpty() && thresh1 != null && thresh2 != null) {
			BestApplicantStrategy thresh = strategyFactory.createStrategy("thAverageCourses");
			Student student = thresh.findBestApplicant(chooseApplicant, thresh1, thresh2);
			thresh1 = null;
			thresh2 = null;
			professorService.assignSubject(subjectAppl, student);
			model.addAttribute("student",student);
			subjectAppl = null;
			chooseApplicant = new ArrayList<Application>();
			listOfApplications = new ArrayList<Application>();
		}
		return "/professor/thresholdApplication";
	}
	
	@RequestMapping("/professor/listTheses")
	public String listTheses(@AuthenticationPrincipal UserDetails userDetails, Model model, @ModelAttribute("title") String title, @RequestParam(name="implGrade", required = false) Double implGrade, @RequestParam(name="repGrade", required = false) Double repGrade, @RequestParam(name="presGrade", required = false) Double presGrade) {
		Optional<User> user = userDAO.findByUsername(userDetails.getUsername());
		int id = user.get().getId();
		List<Thesis> listOfThesis = professorService.listProfessorThesis(professorService.retrieveProfile(id));
		model.addAttribute("listOfThesis",listOfThesis);
		if(!title.isEmpty()) {
			Thesis thesis = thesisDAO.findByTitle(title).get();
			if(thesis != null) {
				if(implGrade != null) {
					thesis.setImplGrade(implGrade);
				}
				if(repGrade != null) {
					thesis.setRepGrade(repGrade);
				}
				if(presGrade != null) {
					thesis.setPresGrade(presGrade);
				}
				thesis.setTotalGrade(thesis.getTotalGrade());
				thesisDAO.save(thesis);
			}
		}
		return "/professor/listTheses";
	}
}
