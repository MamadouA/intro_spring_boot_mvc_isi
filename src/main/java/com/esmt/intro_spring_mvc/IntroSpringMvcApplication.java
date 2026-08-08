package com.esmt.intro_spring_mvc;

import com.esmt.intro_spring_mvc.user.User;
import com.esmt.intro_spring_mvc.user.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class IntroSpringMvcApplication {
	private final UserService userService;
	private final PasswordEncoder passwordEncoder;
	public IntroSpringMvcApplication(UserService userService, PasswordEncoder passwordEncoder) {
		this.userService = userService;
		this.passwordEncoder = passwordEncoder;
	}

	public static void main(String[] args) {
		SpringApplication.run(IntroSpringMvcApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner() {
		return args -> {
			if(!userService.existsByUsername("Souleymane")) {
				userService.create(new User("Souleymane", passwordEncoder.encode("passer1234"), "user"));
			}

			if(!userService.existsByUsername("Najad")) {
				userService.create(new User("Najad", passwordEncoder.encode("passer1234"), "admin"));
			}
		};
	}
}
