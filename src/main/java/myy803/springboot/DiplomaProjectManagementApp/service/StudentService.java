package myy803.springboot.DiplomaProjectManagementApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import myy803.springboot.DiplomaProjectManagementApp.model.*;

@Service
public interface StudentService {

	public void saveProfile(Student student);
	
	public Student retrieveProfile(int id);
	
	public List<Subject> listStudentSubjects();
	
	public void applyToSubject(String title, int id);
}
