package org.smart03.project01.controller;

import lombok.RequiredArgsConstructor;
import org.smart03.project01.Repository.BlogRepository;
import org.smart03.project01.domain.Article;
import org.smart03.project01.dto.AddArticleListRequest;
import org.smart03.project01.dto.ArticleResponse;
import org.smart03.project01.dto.UpdateArticleRequest;
import org.smart03.project01.service.BlogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor

//@RestController와 @Controller의 차이점 (중간고사: 문제 1)
//RestController(주로 JSON이나 XML같은 데이터를 반환하는데 사용됩니다.)
//Controller (주로 MVC(Model,View,Controller)에서 반환할때 사용된다.)

//Serialization 이란? (중간고사: 문제2)(Object에서 JSON으로 변환하는 기술)
//@Controller + @ResponseBody(중간고사: 문제 5)(두가지를 결합한것은 RestController와 동일한 역할을 합니다.)
@RestController
// HTTP response로 Object data를 JSON(Serialization) 형식으로 반환한다.
public class BlogApiController {
  private final BlogRepository blogRepository;
  private final BlogService blogService; // Constructor Dependency Inject(의존성 주입:필수의존성 보장,불변성,테스트 용이)

  //[6.3.2]:1단계 : Blog 글 추가 Method() 작성 ->CRUD/CREATE
  @PostMapping("/api/articles")
  // HTTP protocol 학습(중간고사: 문제4): 인터넷 상에서 데이터를 주고받기 위해 서버/클라이언트 모델을 따르는 프로토콜
  // 통신과정: 클라이언트-> URL분석 및 접속 ->Request header->Request body-> Response header -> Response body -> 클라이언트
  // ResponseEntity를 학습하세요 (중간고사: 문제3)
  // HTTP의 응답의 본문을 매서드 반환값으로 변환한다.(Java 객체를 HttpResponseBody의 본문 ResponseBody 내용으로 Mapping)
  public ResponseEntity<Article> addArticle(@RequestBody AddArticleListRequest request) {
    Article savedArticle = blogService.save(request);
    // request한 resource가 성공적으로 생성되었으며
    // 저장된 Blog 글 정보를 response Object에 담아서 전송한다.

    // response code로 201, 즉, CREATE를 response 하고 Table에 저장된 Object를 반환한다.
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(savedArticle);
  }

  //[6.4] -> [6.4.2] -> 2단계: Blog 글 전체 조회 Method() CRUD/READ의 전체조회
  @GetMapping("/api/articles")
  public ResponseEntity<List<ArticleResponse>> findAllArticles() {
    List<ArticleResponse> articles = blogService.findAll()
        .stream()
        .map(ArticleResponse::new)  // Method Reference
        .toList();
    return ResponseEntity.ok()
        .body(articles);
  }

  // p.151[6-5] -> [6.5.1]
  // 1단계(?) : AddResponse.java DTO - 02 사용
  // 2단계: findArticle() 추가 CRUD/READ의 한건조회
  @GetMapping("/api/articles/{id}")
  public ResponseEntity<ArticleResponse> findArticle(@PathVariable("id") Long id) {
    Article article = blogService.findById(id);
    return ResponseEntity.ok()
        .body(new ArticleResponse(article));
  }

  // 블로그 글 삭제 기능 추가 CRUD/DELETE
  @DeleteMapping("/api/article/{id}") // (id) → {id} 로 수정
  public ResponseEntity<Void> deleteArticle(@PathVariable("id") Long id) {
    blogService.delete(id);
    return ResponseEntity.ok()
        .build();
  }

  //[[4]] 수정 CRUD/UPDATE
  @PutMapping("/api/articles/{id}")
  public ResponseEntity<Article> updateArticle(@PathVariable("id") Long id, @RequestBody UpdateArticleRequest request) {
    Article updatedArticle = blogService.update(id, request);

    return ResponseEntity.ok().body(updatedArticle);
  }

}
