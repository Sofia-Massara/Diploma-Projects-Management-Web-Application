package myy803.springboot.DiplomaProjectManagementApp.model;

import java.util.List;

public interface BestApplicantStrategy {

	public Student findBestApplicant(List<Application> applications, Double th1, Integer th2);
		
}
