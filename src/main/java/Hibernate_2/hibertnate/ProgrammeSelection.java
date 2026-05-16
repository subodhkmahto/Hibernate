package Hibernate_2.hibertnate;

import jakarta.persistence.*;

@Entity
@Table(name = "programme_selection")
public class ProgrammeSelection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFormNo() {
		return formNo;
	}

	public void setFormNo(String formNo) {
		this.formNo = formNo;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Admission getAdmission() {
		return admission;
	}

	public void setAdmission(Admission admission) {
		this.admission = admission;
	}

	private String formNo;

    private Long userId;

    // Optional Back Mapping
    @OneToOne(mappedBy = "programmeSelection")
    private Admission admission;

    // Getter Setter
}