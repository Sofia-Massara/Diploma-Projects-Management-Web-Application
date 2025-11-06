package myy803.springboot.DiplomaProjectManagementApp.service;

import org.springframework.stereotype.Service;

import java.util.List;
import myy803.springboot.DiplomaProjectManagementApp.model.*;

@Service
public interface ProfessorService {
	
	public Professor retrieveProfile(int id); 
	
	public void saveProfile(Professor professor);
	
	public List<Subject> listProfessorSubjects(Professor professor);
	
	public void addSubject(int id, Subject subject);
	
	public List<Application> listApplications(String subject_title,Professor professor);
	
	public List<Thesis> listProfessorThesis(Professor professor);
	
	public void assignSubject(String title,Student student);

	public void removeSubject(String title);


	
}



