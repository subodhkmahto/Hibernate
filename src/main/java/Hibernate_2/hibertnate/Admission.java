package Hibernate_2.hibertnate;

import jakarta.persistence.*;

@Entity
@Table(name = "admission")
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getFormNumber() {
		return formNumber;
	}

	public void setFormNumber(String formNumber) {
		this.formNumber = formNumber;
	}

	public void setId(Long id) {
		this.id = id;
	}

	private Long userId;

    private String formNumber;

    @OneToOne
    @JoinColumn(name = "programme_selection_id")
    private ProgrammeSelection programmeSelection;

    // Getter Setter

    public Long getId() {
        return id;
    }

    public ProgrammeSelection getProgrammeSelection() {
        return programmeSelection;
    }

    public void setProgrammeSelection(ProgrammeSelection programmeSelection) {
        this.programmeSelection = programmeSelection;
    }
}