package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.EmployeeInfo;

@SpringBootApplication
public class BootProj07DataInjectionYmlApplication 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext ctx = SpringApplication.run(BootProj07DataInjectionYmlApplication.class, args);
		EmployeeInfo e = ctx.getBean("em",EmployeeInfo.class);
		System.out.println(e);
		ctx.close();
	}
}
