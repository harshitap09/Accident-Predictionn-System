package com.jia.accidentprediction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class AccidentpredictionApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccidentpredictionApplication.class, args);
	}

}
