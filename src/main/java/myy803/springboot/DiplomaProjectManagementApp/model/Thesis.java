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
@Table(name="thesis")
public class Thesis {
	
	@Id
	@Column(name="thesis_title")
	private String title;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private Professor professor;
	
	@OneToMany(mappedBy="thesis")
	private List<Professor> professors = new ArrayList<Professor>();
	
	@OneToOne(fetch=FetchType.LAZY, cascade=CascadeType.ALL)
	@JoinColumn(name="subject_title")
	private Subject subject;
	
	@Column(name="total_grade")
	private Double totalGrade;
	
	@Column(name="implementation_grade")
	private Double implGrade;
	
	@Column(name="report_grade")
	private Double repGrade;
	
	@Column(name="presentation_grade")
	private Double presGrade;
	
	
	@OneToOne(mappedBy="thesis", cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	private Student student;

	public Thesis(String title, Professor supervisor, Subject subject) {
		super();
		this.title = title;
		this.professor = supervisor;
		this.subject = subject;
		this.totalGrade = 0.0;
		this.implGrade = 0.0;
		this.repGrade = 0.0;
		this.presGrade = 0.0;
	}
	
	public Thesis() {
		this.totalGrade = 0.0;
		this.implGrade = 0.0;
		this.repGrade = 0.0;
		this.presGrade = 0.0;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Professor getProfessor() {
		return professor;
	}

	public void setProfessor(Professor supervisor) {
		this.professor = supervisor;
	}

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public Double getTotalGrade() {
		calculateGrade();
		return totalGrade;
	}

	public void setTotalGrade(Double totalGrade) {
		this.totalGrade = totalGrade;
	}
	
	public List<Professor> getProfessors() {
		return professors;
	}

	public void setProfessors(List<Professor> professors) {
		this.professors = professors;
	}

	public Double getImplGrade() {
		return implGrade;
	}

	public void setImplGrade(Double implGrade) {
		this.implGrade = implGrade;
	}

	public Double getRepGrade() {
		return repGrade;
	}

	public void setRepGrade(Double repGrade) {
		this.repGrade = repGrade;
	}

	public Double getPresGrade() {
		return presGrade;
	}

	public void setPresGrade(Double presGrade) {
		this.presGrade = presGrade;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public void calculateGrade() {
		totalGrade = 0.7*implGrade + 0.15*repGrade + 0.15*presGrade;
	}
}
