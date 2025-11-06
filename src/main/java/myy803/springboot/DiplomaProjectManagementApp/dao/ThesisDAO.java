package myy803.springboot.DiplomaProjectManagementApp.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.springboot.DiplomaProjectManagementApp.model.*;

public interface ThesisDAO extends JpaRepository<Thesis, String>{
	
		Optional<Thesis> findByTitle(String title);
		
		Optional<Thesis> deleteByTitle(String title);
		
		Optional<List<Thesis>> findByProfessor(Professor professor);
}