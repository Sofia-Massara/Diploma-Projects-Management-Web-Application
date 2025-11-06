package myy803.springboot.DiplomaProjectManagementApp.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ThresholdAvgCoursesStrategy implements BestApplicantStrategy{

	@Override
	public Student findBestApplicant(List<Application> applications, Double th1, Integer th2) {
		List<Student> students = new ArrayList<Student>();
		for(Application appl: applications) {
			if(appl.getStudent().getAvgGrade() > th1 && appl.getStudent().getRemainingCourses() < th2) {
				students.add(appl.getStudent());
			}
		}
		
		if(students.size() == 1)
			return students.get(0);
		else if(students.size() > 1){
			Random rand = new Random();
			int randNum = rand.nextInt(students.size());
			return students.get(randNum);
		}
		else
			return null;
	}

}
