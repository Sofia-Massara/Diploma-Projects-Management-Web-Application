package myy803.springboot.DiplomaProjectManagementApp.model;

import java.util.List;

public class FewestCoursesStrategy implements BestApplicantStrategy{

	@Override
	public Student findBestApplicant(List<Application> applications, Double th1, Integer th2) {
		Student best = null;
		Student temp = null;
		for(Application appl: applications) {
			temp = appl.getStudent();
			if(best == null || best.getRemainingCourses() > temp.getRemainingCourses()) {
				best = temp;
			}
		}
		return best;
	}

}
