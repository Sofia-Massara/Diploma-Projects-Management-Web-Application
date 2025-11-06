package myy803.springboot.DiplomaProjectManagementApp.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.springboot.DiplomaProjectManagementApp.model.*;

public interface ProfessorDAO extends JpaRepository<Professor, Integer>{
	
	Optional<Professor> findById(int id);

	Optional<Professor> deleteById(int id);
	
	Professor findByName(String name);
}
