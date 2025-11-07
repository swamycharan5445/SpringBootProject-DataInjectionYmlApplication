package com.nt.sbeans;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("em")
@Data
@ConfigurationProperties(prefix = "emp.aa")
public class EmployeeInfo 
{
	private String name;
	private Integer id;
	private String addrs;
	private Float sal;

}
