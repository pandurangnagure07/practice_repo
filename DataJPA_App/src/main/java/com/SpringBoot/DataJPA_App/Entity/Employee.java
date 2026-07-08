package com.SpringBoot.DataJPA_App.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity  //For @Entity Setters and getters are mandatory
@Table  //Map class name as table name
public class Employee {

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", empCountry='" + empCountry + '\'' +
                ", empSalary=" + empSalary +
                ", empGender='" + empGender + '\'' +
                '}';
    }


    @Id //Mandatory Using @Id making this variable primary key with the table
    private Integer empId;

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public Double getEmpSalary() {
        return empSalary;
    }

    public void setEmpSalary(Double empSalary) {
        this.empSalary = empSalary;
    }

    public String getEmpGender() {
        return empGender;
    }

    public void setEmpGender(String empGender) {
        this.empGender = empGender;
    }

    public String getEmpCountry() {
        return empCountry;
    }

    public void setEmpCountry(String empCountry) {
        this.empCountry = empCountry;
    }

    @Column //For map variable name with table column name
    private String empName;

    private Double empSalary;

    private String empGender;

    private String empCountry;
}
