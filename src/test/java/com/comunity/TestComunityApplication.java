package com.comunity;

import org.springframework.boot.SpringApplication;

public class TestComunityApplication {

  public static void main(String[] args) {
    SpringApplication.from(ComunityApplication::main).with(TestcontainersConfiguration.class)
        .run(args);
  }

}
