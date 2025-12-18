package com.vinnilmg.checkstyle_example;

import com.vinnilmg.checkstyle_example.dto.Address;
import com.vinnilmg.checkstyle_example.dto.Person;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;


@SpringBootApplication
public class CheckstyleExampleApplication {



	public static void main(String[] args) {
		Address address = new Address("Rua 1", 20);
		Person person = new Person("Vinni", 20, address);
		List <String> list = new ArrayList<> ();

		SpringApplication.run(CheckstyleExampleApplication.class, args);
    }
}
