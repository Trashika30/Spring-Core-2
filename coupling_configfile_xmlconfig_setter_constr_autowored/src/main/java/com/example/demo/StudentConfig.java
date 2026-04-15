package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig {

    @Bean(name = "student1")
    public Student getStudent() {
        Student s1 = new Student();
        s1.setId(90);
        s1.setName("Ravi");
        return s1;
    }

    @Bean(name = "college1")
    public College getCollege1() {

        College c1 = new College();

        c1.setC_id(1);
        c1.setC_name("ABC College");
        c1.setS1(getStudent());
        return c1;
    }

}
