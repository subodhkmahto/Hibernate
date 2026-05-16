package Hibernate_2.hibertnate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        System.out.println("Hello World!");

        // Configuration
        Configuration cfg = new Configuration();
        cfg.configure();

        // SessionFactory
        SessionFactory factory = cfg.buildSessionFactory();

        // Session
        Session session = factory.openSession();

        // Transaction
        Transaction tx = session.beginTransaction();

        // Employee Object
        Employe emp = new Employe();
        emp.setEmployeName("Subodh Kumar Mahto");
        emp.setDepartment("IT Department");
      
       
        
        Employe emp1=new Employe();
        emp1.setDepartment("HR Department");
        emp1.setEmployeName("Subodh kumar ");

        // Project Object
        Project project = new Project();
        project.setProjectName("Chat Bot");

        Project project2 = new Project();
        project2.setProjectName("AI/ML");
        
        
        emp.setProject(project);
		emp1.setProject(project2);
		
		session.persist(emp);
		session.persist(emp1);
        
        
//        emp.setProject(project);
//        emp1.setProject(project2);
//        
//        // Save Objects
//        session.persist(project2);
//        session.persist(emp1);
//        session.persist(emp);
//        session.persist(project);

		
		ProgrammeSelection ps = new ProgrammeSelection();
		ps.setFormNo("FORM101");

		Admission ad = new Admission();
		ad.setFormNumber("ADM001");

		ad.setProgrammeSelection(ps);

		session.persist(ps);
		session.persist(ad);
		
        // Commit
        tx.commit();

        // Close
        session.close();
        factory.close();

        System.out.println("Data Saved Successfully");
    }
}