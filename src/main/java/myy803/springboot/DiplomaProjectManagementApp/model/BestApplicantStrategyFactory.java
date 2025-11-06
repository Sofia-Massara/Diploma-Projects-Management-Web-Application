package myy803.springboot.DiplomaProjectManagementApp.model;

import org.springframework.beans.factory.annotation.Autowired;

import myy803.springboot.DiplomaProjectManagementApp.service.ProfessorService;

public class BestApplicantStrategyFactory {
	@Autowired
	private ProfessorService professorService;
	
	public BestApplicantStrategy createStrategy(String mode) {
		if(mode == null || mode.isEmpty())
			return null;
		switch(mode) {
		case "random":
			RandomStrategy random = new RandomStrategy();
			return random;
		case "bestAverageCourses":
			BestAvgGradeStrategy bestAvg = new BestAvgGradeStrategy();
			return bestAvg;
		case "remainingCourses":
			FewestCoursesStrategy fewestCourses = new FewestCoursesStrategy();
			return fewestCourses;
		case "thAverageCourses":
			ThresholdAvgCoursesStrategy thresholdStrategy = new ThresholdAvgCoursesStrategy();
			return thresholdStrategy;
		default:
			return null;
		}
	}
}
