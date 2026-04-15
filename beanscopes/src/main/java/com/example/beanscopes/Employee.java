package com.example.beanscopes;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Employee {

    int empid;
    String empname;

    public Employee(int empid, String empname) {
        this.empid = empid;
        this.empname = empname;
    }

    public Employee() {

    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getEmpname() {
        return empname;
    }

    public void setEmpname(String empname) {
        this.empname = empname;
    }

    @Override
    public String toString() {
        return "Employee{"
                + "empid=" + empid
                + ", empname='" + empname + '\''
                + '}';

    }

    @PostConstruct
    public void start() {
        System.out.println("Employee started working");
    }

    @PreDestroy
    public void stop() {
        System.out.println("Employee stopped working");
    }

}
