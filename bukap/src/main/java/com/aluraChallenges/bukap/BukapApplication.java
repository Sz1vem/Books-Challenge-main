package com.aluraChallenges.bukap;

import com.aluraChallenges.bukap.main.Main;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BukapApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(BukapApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Main main = new Main();
        main.showMenu();

    }
}
