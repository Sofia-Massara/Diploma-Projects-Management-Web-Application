package myy803.springboot.DiplomaProjectManagementApp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.springboot.DiplomaProjectManagementApp.dao.*;
import myy803.springboot.DiplomaProjectManagementApp.model.*;

@Service
public class ProfessorServiceImpl implements ProfessorService{
	
	@Autowired
	private ProfessorDAO professorDAO;
	
	@Autowired
	private SubjectDAO subjectDAO;
	
	@Autowired
	private StudentDAO studentDAO;
	
	@Autowired
	private ThesisDAO thesisDAO;
	
	@Autowired
	private ApplicationDAO applicationDAO;
	
	@Autowired
	private StudentService studentService;
	
	 
	
	public ProfessorServiceImpl(ProfessorDAO professorDAO, SubjectDAO subjectDAO, StudentDAO studentDAO,ThesisDAO thesisDAO, ApplicationDAO applicationDAO){
			this.professorDAO = professorDAO;
			this.subjectDAO = subjectDAO;
			this.studentDAO = studentDAO;
			this.thesisDAO = thesisDAO;
			this.applicationDAO = applicationDAO;
		}

	@Override
	public Professor retrieveProfile(int id) {  
		Optional<Professor>  professor = professorDAO.findById(id);
		return professor.get();
	}
	
	@Override
	public void saveProfile(Professor professor) {
		professorDAO.save(professor);
	}
	
	@Override
	public List<Subject> listProfessorSubjects(Professor professor){
		List<Subject> subject = new ArrayList<Subject>();
		subject = subjectDAO.findByProfessor(professor);
		return subject;
	}
	
	@Override
	public void addSubject(int id, Subject subject) {
		Optional<Professor>  professor = professorDAO.findById(id);
		subjectDAO.save(subject);
		List<Subject> subjects = professor.get().getSbsupervise();
		subjects.add(subject);
		professor.get().setSbsupervise(subjects);
		
	}

	@Override
	public List<Application> listApplications(String subject_title, Professor professor){
		List<Subject> subject = subjectDAO.findByProfessor(professor);
		ArrayList<Application> listOfApplications = new ArrayList<Application>();
		for(int i=0; i<subject.size();i++) {
			if(subject.get(i).getTitle().equals(subject_title)) {
				listOfApplications.addAll(subject.get(i).getApplications());
			}
		}
		return listOfApplications;
	}
	
	@Override
	public List<Thesis> listProfessorThesis(Professor professor){
		Optional<List<Thesis>> thesis = thesisDAO.findByProfessor(professor);
		return thesis.get();
	}
	
	@Transactional
	@Override
	public void assignSubject(String title,Student student) {
		Subject subject = subjectDAO.findByTitle( title);
		System.out.println(title);
		Thesis thesis = new Thesis(title,subject.getProfessor() ,subject);
		student.setThesis(thesis);
		thesisDAO.save(thesis);
		studentService.saveProfile(student);
		applicationDAO.deleteByStudent(student);
	}
	
	@Override
    public void removeSubject(String title) {
        subjectDAO.deleteByTitle(title);
    }
}
