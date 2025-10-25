package com.aima.aima_alerts;

/*import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AimaAlertsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AimaAlertsApplication.class, args);
	}

}*/

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class AimaAlertsApplication {
	public static void main(String[] args) {
		SpringApplication.run(AimaAlertsApplication.class, args);
	}
}
