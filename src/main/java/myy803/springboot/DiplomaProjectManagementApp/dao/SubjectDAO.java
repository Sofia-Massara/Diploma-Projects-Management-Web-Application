package myy803.springboot.DiplomaProjectManagementApp.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import myy803.springboot.DiplomaProjectManagementApp.model.*;


public interface SubjectDAO extends JpaRepository<Subject, String>{
	
	Subject findByTitle(String title);
	
	
	List<Subject> findByProfessor(Professor professor);
	
	void deleteByTitle(String title);
}
