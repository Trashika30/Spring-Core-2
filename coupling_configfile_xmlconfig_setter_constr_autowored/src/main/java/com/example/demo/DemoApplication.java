package com.example.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DemoApplication {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(StudentConfig.class);

        //using annotation
        Student s1 = (Student) context.getBean("student1");
        System.out.println(s1.toString1());

        College c1 = (College) context.getBean("college1");
        System.out.println(c1.toString());

        //using setter injection

        /*   Employee e1 = (Employee) context.getBean("emp1");
        Employee e2 = (Employee) context.getBean("emp2");

        System.out.println(e1.toString());
        System.out.println(e2.toString());

        Department d1 = (Department) context.getBean("dept1");

        System.out.println(d1.toString());

        System.out.println(d1.getEmp().toString());

        Student s1 = (Student) context.getBean("s1");

        System.out.println(s1.toString()); */
        //constructor injection
        ApplicationContext cont = new ClassPathXmlApplicationContext("beans.xml");
        Employee e3 = (Employee) cont.getBean("emp3");
        System.out.println(e3.toString());

        Department d2 = (Department) cont.getBean("dept2");
        System.out.println(d2.toString());
        System.out.println(d2.getEmp().toString());

        Employee e4 = (Employee) cont.getBean("emp4");
        System.out.println(e4.toString());

        Department d3 = (Department) cont.getBean("dept3");
        System.out.println(d3.toString());
        System.out.println(d3.getEmp().toString());

    }
}
