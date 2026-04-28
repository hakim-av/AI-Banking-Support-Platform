package com.appineco.aibankingsupportplatform;

import org.springframework.boot.SpringApplication;

public class TestAiBankingSupportPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.from(AiBankingSupportPlatformApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
