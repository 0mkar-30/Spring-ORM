package com.example.demo.model;

import org.springframework.orm.hibernate3.HibernateTemplate;

public class EmployeDao {
	
	HibernateTemplate template;
	
	// Setter Method: XML configuration ke zariye Spring isme template inject karega
		// (Setter Injection)
	public void setTemplate(HibernateTemplate template) {
		
		this.template= template;
		
	}
	
	
	public void saveEmp(Employee e) {
		
		template.save(e);
	}
	
	public void updateEmp(Employee e) {
		
		template.update(e);
	}

}
