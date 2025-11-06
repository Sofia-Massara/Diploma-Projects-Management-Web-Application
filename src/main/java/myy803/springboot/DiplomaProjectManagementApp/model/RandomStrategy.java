package myy803.springboot.DiplomaProjectManagementApp.model;

import java.util.List;
import java.util.Random;

public class RandomStrategy implements BestApplicantStrategy{

	@Override
	public Student findBestApplicant(List<Application> applications, Double th1, Integer th2) {
		Random rand = new Random();
		
		int randNum = rand.nextInt(applications.size());
		return applications.get(randNum).getStudent();
	}

}
