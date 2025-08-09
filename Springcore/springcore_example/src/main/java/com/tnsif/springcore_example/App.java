package com.tnsif.springcore_example;

/**
 * Hello world!
 *
 */
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        // Use ClassPathXmlApplicationContext so we can close it later
        ClassPathXmlApplicationContext context =  new ClassPathXmlApplicationContext("ApplicationContext.xml");

        College c1 = context.getBean("smvec", College.class);
        c1.display();

        College c2 = context.getBean("mvit", College.class);
        c2.display();

       context.close();
    }
}