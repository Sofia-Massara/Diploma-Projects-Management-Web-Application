package myy803.springboot.DiplomaProjectManagementApp.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.springboot.DiplomaProjectManagementApp.model.*;

public interface StudentDAO extends JpaRepository<Student, Integer>{
	
	Optional<Student> findById(int id);
	
	Optional<Student> deleteById(int id);
	
	Student findByName(String name);
	
}
