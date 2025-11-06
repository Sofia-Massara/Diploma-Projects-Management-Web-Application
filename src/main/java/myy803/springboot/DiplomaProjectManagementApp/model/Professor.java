package myy803.springboot.DiplomaProjectManagementApp.model;

import java.util.ArrayList;
import java.util.List;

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
@Table(name="professors")
public class Professor {

	@Id
	private int id;
	
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="user_id", referencedColumnName="user_id")
	private User user;
	
	@Column(name="professor_name")
	private String name;
	
	@Column(name="speciality")
	private String speciality;
	
	@OneToMany(mappedBy = "professor",fetch = FetchType.LAZY)
	private List<Thesis> thsupervise = new ArrayList<Thesis>();
	
	@OneToMany(mappedBy = "professor",fetch = FetchType.LAZY)
	private List<Subject> sbsupervise = new ArrayList<Subject>();
	
	@ManyToOne
	@JoinColumn(name = "thesis_title")
	private Thesis thesis;
	
	@ManyToOne
	@JoinColumn(name="subject_title")
	private Subject subject;

	public Professor(int id) {
		super();
		this.id = id;
		this.name = "none";
		this.speciality = "none";
	}
	
	public Professor() {
		this.name = "none";
		this.speciality = "none";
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

	public String getSpeciality() {
		return speciality;
	}

	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}

	public Thesis getThesis() {
		return thesis;
	}

	public void setThesis(Thesis thesis) {
		this.thesis = thesis;
	}

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public List<Thesis> getThsupervise() {
		return thsupervise;
	}

	public void setThsupervise(List<Thesis> thsupervise) {
		this.thsupervise = thsupervise;
	}

	public List<Subject> getSbsupervise() {
		return sbsupervise;
	}

	public void setSbsupervise(List<Subject> sbsupervise) {
		this.sbsupervise = sbsupervise;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
