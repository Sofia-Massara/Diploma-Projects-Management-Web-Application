package myy803.springboot.DiplomaProjectManagementApp.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import myy803.springboot.DiplomaProjectManagementApp.model.*;

public interface ApplicationDAO extends JpaRepository<Application, Integer>{

	Optional<Application> findById(int id);
	
	Optional<Application> deleteById(int id);
	
	Optional<Application> deleteByStudent(Student student);
	
}
