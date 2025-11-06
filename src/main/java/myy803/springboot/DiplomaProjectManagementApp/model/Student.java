package myy803.springboot.DiplomaProjectManagementApp.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="students")
public class Student {

	@Id
	private int id;
	
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="user_id", referencedColumnName="user_id")
	private User user;
	
	@Column(name="student_name")
	private String name;
	
	@Column(name="yearStudies")
	private Integer yearStudies;
	
	@Column(name="avgGrade")
	private Double avgGrade;
	
	@Column(name="remainingCourses")
	private Integer remainingCourses;
	
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="thesis_title")
	private Thesis thesis;
	
	@OneToMany(mappedBy="student")
	private List<Application> applications = new ArrayList<Application>();
	
	
	public Student(int id) {
		super();
		this.id = id;
	}
	
	public Student() {
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getYearStudies() {
		return yearStudies;
	}

	public void setYearStudies(Integer yearStudies) {
		this.yearStudies = yearStudies;
	}

	public Double getAvgGrade() {
		return avgGrade;
	}

	public void setAvgGrade(Double avgGrade) {
		this.avgGrade = avgGrade;
	}

	public Integer getRemainingCourses() {
		return remainingCourses;
	}

	public void setRemainingCourses(Integer remainingCourses) {
		this.remainingCourses = remainingCourses;
	}

	public Thesis getThesis() {
		return thesis;
	}

	public void setThesis(Thesis thesis) {
		this.thesis = thesis;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<Application> getApplications() {
		return applications;
	}

	public void setApplications(List<Application> applications) {
		this.applications = applications;
	}
}
