package ru.hse.hrmdemo7;

import org.springframework.boot.SpringApplication;

public class TestHrmDemo7Application {

    public static void main(String[] args) {
        SpringApplication.from(HrmDemo7Application::main).with(TestcontainersConfiguration.class).run(args);
    }

}
