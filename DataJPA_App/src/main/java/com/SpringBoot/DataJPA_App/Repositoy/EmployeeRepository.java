package com.SpringBoot.DataJPA_App.Repositoy;

import com.SpringBoot.DataJPA_App.Entity.Employee;
import org.springframework.data.repository.CrudRepository;

public interface EmployeeRepository extends CrudRepository<Employee,Integer> {   //It is a marker Interface


}
