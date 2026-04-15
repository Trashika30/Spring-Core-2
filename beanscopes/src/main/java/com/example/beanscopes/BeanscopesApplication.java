package com.example.beanscopes;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BeanscopesApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
        Item i1 = (Item) context.getBean("item1");
        System.out.println(i1.toString());
        Item i2 = (Item) context.getBean("item1");
        System.out.println(i2.toString());

        System.out.println(i1 == i2);

        //nested bean
        Department d1 = (Department) context.getBean("dept1");
        System.out.println(d1.toString());

        //bean life cycle in xml
        Employee e1 = (Employee) context.getBean("emp1");
        System.out.println(e1);
        context.registerShutdownHook();

        //bean life cycle in annotation
        Employee e2 = (Employee) context.getBean("emp2");
        System.out.println(e2);
        context.registerShutdownHook();
    }

}
