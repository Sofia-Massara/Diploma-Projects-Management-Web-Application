package myy803.springboot.DiplomaProjectManagementApp.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.springboot.DiplomaProjectManagementApp.model.User;

public interface UserDAO extends JpaRepository<User, Integer> {
	
	Optional<User> findByUsername(String username);
	
	Optional<User> findById(int id);
	
	Optional<User> deleteById(int id);
}
