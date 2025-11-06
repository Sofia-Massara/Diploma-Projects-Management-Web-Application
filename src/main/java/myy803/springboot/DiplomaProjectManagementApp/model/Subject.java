package myy803.springboot.DiplomaProjectManagementApp.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="subjects")
public class Subject {

	
	@Id
	@Column(name="subject_title", unique = true)
	private String title;

	@Column(name="objective")
	private String objective;
	
	@OneToMany(mappedBy = "subject")
	private List<Professor> supervisor = new ArrayList<Professor>();
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private Professor professor;
	
	@OneToOne(mappedBy="subject", cascade = CascadeType.ALL, fetch=FetchType.LAZY)
	private Thesis thesis;
	
	@OneToMany(mappedBy="subject" )///manytoone)
	private List<Application> applications = new ArrayList<Application>();

	public Subject(/*int id,*/ String title) {
		super();
		//this.id = id;
		this.title = title;
	}
	
	public Subject() {
		
	}
	
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
	public String getΟbjective() {
		return objective;
	}

	public void setΟbjective(String objective) {
		this.objective = objective;
	}

	public List<Professor> getSupervisor() {
		return supervisor;
	}

	public void setSupervisor(List<Professor> supervisor) {
		this.supervisor = supervisor;
	}

	public Professor getProfessor() {
		return professor;
	}

	public void setProfessor(Professor professor) {
		this.professor = professor;
	}

	public Thesis getThesis() {
		return thesis;
	}

	public void setThesis(Thesis thesis) {
		this.thesis = thesis;
	}

	public List<Application> getApplications() {
		return applications;
	}

	public void setApplications(List<Application> applications) {
		this.applications = applications;
	}
	
	public String getObjective() {
		return objective;
	}

	public void setObjective(String objective) {
		this.objective = objective;
	}
}
