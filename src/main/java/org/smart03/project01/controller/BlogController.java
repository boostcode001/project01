package org.smart03.project01.controller;

import org.smart03.project01.domain.Article;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

//@Rest
@RestController
//HTTP response로 Object data를 JSON(Serialization) 형식으로 반환한다.
public class BlogController {
  //[6.3.2]:1단계 : Blog 글 추가 Method() 작성
  @PostMapping()
  public  ResponseEntity<Article> addArticle(){

  }

}
