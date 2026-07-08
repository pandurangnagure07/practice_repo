package com.SpringBoot.DataJPA_App;

import com.SpringBoot.DataJPA_App.Entity.Employee;
import com.SpringBoot.DataJPA_App.Repositoy.EmployeeRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DataJpaAppApplication {

	public static void main(String[] args) {
		org.springframework.context.ConfigurableApplicationContext context=SpringApplication.run(DataJpaAppApplication.class, args);

		EmployeeRepository repo=context.getBean(EmployeeRepository.class);


		Employee emp=new Employee();
		emp.setEmpId(1);
		emp.setEmpName("Pratik");
		emp.setEmpCountry("India");
		emp.setEmpSalary(30000.00);
		emp.setEmpGender("Male");


		emp.setEmpId(2);
		emp.setEmpName("Pratik");
		emp.setEmpCountry("India");
		emp.setEmpSalary(20000.00);
		emp.setEmpGender("Male");


		emp.setEmpId(3);
		emp.setEmpName("Pratik");
		emp.setEmpCountry("India");
		emp.setEmpSalary(20000.00);
		emp.setEmpGender("male");

		emp.setEmpId(5);
		emp.setEmpName("Pranav");
		emp.setEmpCountry("India");
		emp.setEmpSalary(450000.00);
		emp.setEmpGender("Male");

		emp.setEmpId(4);
		emp.setEmpName("Pandurang");
		emp.setEmpCountry("India");
		emp.setEmpSalary(40000.00);
		emp.setEmpGender("Male");

		//repo.save(emp); //Upsert method and acts like a pollymorphism or polymorphic method upsert- single method can perform Update + insert record so it is known as upsert method


		Employee emp2=new Employee();
		emp.setEmpId(7);
		emp.setEmpName("Pranav");
		emp.setEmpCountry("India");
		emp.setEmpSalary(450000.00);
		emp.setEmpGender("Male");


		//List<Employee> emplist1 = Arrays.asList(emp1,emp2,emp3);
		//repo.saveAll(emplist1);
		//repo.save(emp); //Upsert method and acts like a pollymorphism or polymorphic method upsert- single method can perform Update + insert record so it is known as upsert method

		Employee emp1=new Employee();
		emp1.setEmpId(6);
		emp1.setEmpName("Pranav");
		emp1.setEmpCountry("India");
		emp1.setEmpSalary(450000.00);
		emp1.setEmpGender("Male");

		Employee emp3=new Employee();
		emp3.setEmpId(8);
		emp3.setEmpName("Pranav");
		emp3.setEmpCountry("India");
		emp3.setEmpSalary(450000.00);
		emp3.setEmpGender("Male");

		List<Employee> emplist1 = Arrays.asList(emp3);
		//repo.saveAll(emplist1);

		Optional<Employee> byId= repo.findById(7);
		if (byId.isPresent()){
			System.out.println("Present:" +byId.get());
		}

		System.out.println("******* Record Inserted *********");


		//System.out.println(repo.getClass().getName());



	}


}
