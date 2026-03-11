package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Date;

@SpringBootApplication
public class FsadexamApplication implements CommandLineRunner
{

@Autowired
CourseRepository repo;

public static void main(String[] args)
{
SpringApplication.run(FsadexamApplication.class,args);
}

@Override
public void run(String... args) throws Exception
{

Course c = new Course();
c.setName("Java");
c.setDescription("Programming Course");
c.setDate(new Date());
c.setStatus("Active");

repo.save(c);

Course course = repo.findById(1).orElse(null);

if(course!=null)
{
System.out.println(course.getId()+" "+course.getName()+" "+course.getDescription());
}

}

}