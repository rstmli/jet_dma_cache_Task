package com.gaancafe.wellomcemessage.studend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class StudEndApplication {

  public static void main(String[] args) {
    SpringApplication.run(StudEndApplication.class, args);
  }

}
