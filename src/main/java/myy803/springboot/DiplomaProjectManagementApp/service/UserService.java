package myy803.springboot.DiplomaProjectManagementApp.service;

import org.springframework.stereotype.Service;

import myy803.springboot.DiplomaProjectManagementApp.model.User;

@Service
public interface UserService {
	public void saveUser(User user);
    public boolean isUserPresent(User user);
    public User findById(int id);
}
