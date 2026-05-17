package Hibernate_2.hibertnate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "employe_name")
    private String employeName;

    private String department;
    
    
//    @OneToMany( mappedBy = "project",
//                cascade = CascadeType.ALL,
//    	        fetch = FetchType.LAZY
//    	        )
    
//    @OneToOne
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="prj_id")
    private Project project;

    // Default Constructor
    public Employe() {
    }

    // Parameterized Constructor
    public Employe(long id, String employeName, String department,Project project) {
        this.id = id;
        this.employeName = employeName;
        this.department = department;
        this.project=project;
    }
    
    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    // Getter Setter
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEmployeName() {
        return employeName;
    }

    public void setEmployeName(String employeName) {
        this.employeName = employeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}