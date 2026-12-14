package com.api.students;

import com.api.students.DependencyInjection.Car;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StudentsApplication {

	public static void main(String[] args) {
//		ConfigurableApplicationContext context = SpringApplication.run(StudentsApplication.class, args);
//
//		Car car = context.getBean(Car.class);
//		car.drive();

		SpringApplication.run(StudentsApplication.class, args);
	}

}
