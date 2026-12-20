package com.DemoSpring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context=new  ClassPathXmlApplicationContext("spring2.xml");
    	 Dev d=context.getBean(Dev.class);
    	 System.out.println(d.getAge());
    	    }
    
}
