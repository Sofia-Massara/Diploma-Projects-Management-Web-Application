package myy803.springboot.DiplomaProjectManagementApp.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.springboot.DiplomaProjectManagementApp.dao.*;
import myy803.springboot.DiplomaProjectManagementApp.model.*;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private ProfessorDAO professorDAO;
	
	@Autowired
	private SubjectDAO subjectDAO;
	
	@Autowired
	private StudentDAO studentDAO;
	
	@Autowired
	private ThesisDAO thesisDAO;
	
	@Autowired
	private ApplicationDAO applicationDAO;
	
	
	
	
	public StudentServiceImpl(ProfessorDAO professorDAO, SubjectDAO subjectDAO, StudentDAO studentDAO,ThesisDAO thesisDAO, ApplicationDAO applicationDAO) {
		this.professorDAO = professorDAO;
		this.subjectDAO = subjectDAO;
		this.studentDAO = studentDAO;
		this.thesisDAO = thesisDAO;
		this.applicationDAO = applicationDAO;
	}

	@Override
	public void saveProfile(Student student) {
		studentDAO.save(student);
	}

	@Override
	public Student retrieveProfile(int id) {
		Optional<Student>  student = studentDAO.findById(id);
		return student.get();
	}

	@Override
	public List<Subject> listStudentSubjects() {
		return subjectDAO.findAll();
	}

	@Override
	public void applyToSubject(String title, int id) {
		Optional<Student>  student = studentDAO.findById(id);
		Subject subject = subjectDAO.findByTitle(title);
		saveProfile(student.get());
		if(subject != null) {
			Application application = new Application(student.get(),subject);
			List<Application> studentList =  student.get().getApplications();
			studentList.add(application);
			student.get().setApplications(studentList);
			List<Application> subjectList =  subject.getApplications();
			subjectList.add(application);
			subject.setApplications(subjectList);
			subjectDAO.save(subject);
			applicationDAO.save(application);
		}
		
	}
	
}



