package com.example.demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.demo.model.EmployeDao;
import com.example.demo.model.Employee;

@SpringBootApplication
@ImportResource("classpath:Applicationcontext.xml")
public class HibernateOrmApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateOrmApplication.class, args);
		
		// IoC Container ko load karna XML file ke zariye
		ApplicationContext context =new ClassPathXmlApplicationContext("Applicationcontext.xml");
		
		//  XML file me 'd' id se jo Bean define hai (EmployeDao), usey fetch karna
		EmployeDao dao = (EmployeDao) context.getBean("d");
		
		
		Employee e =new Employee();
		
		e.setId(101);
		e.setName("Bagmare");
		e.setSalary(10000000);
		
		dao.saveEmp(e);
		
		System.out.println("Data are Inserted");
	}

}
