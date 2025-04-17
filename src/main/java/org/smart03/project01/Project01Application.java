package org.smart03.project01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

//Entity.java와 연결 ->(article.java)? 영상상으로 그림으로 그린 부분을 유추했을때 가장 가능성 높음
@EnableJpaAuditing
@SpringBootApplication
public class Project01Application {
  public static void main(String[] args) {
    SpringApplication.run(Project01Application.class, args);
  }
}

