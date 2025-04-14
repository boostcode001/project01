package org.smart03.project01.controller;

import lombok.RequiredArgsConstructor;
import org.smart03.project01.Repository.BlogRepository;
import org.smart03.project01.domain.Article;
import org.smart03.project01.dto.AddArticleListRequest;
import org.smart03.project01.dto.ArticleResponse;
import org.smart03.project01.service.BlogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
//@Rest
@RestController
// HTTP response로 Object data를 JSON(Serialization) 형식으로 반환한다.
public class BlogApiController {

  private final BlogRepository blogRepository;
  private final BlogService blogService; // Constructor Dependency Inject

  //[6.3.2]:1단계 : Blog 글 추가 Method() 작성
  @PostMapping()
  // HTTP protocol 학습(중간고사: 문제4)
  // ResponseEntity를 학습하세요 (중간고사: 문제3)
  public ResponseEntity<Article> addArticle(@RequestBody AddArticleListRequest request) {
    Article savedArticle = blogService.save(request);
    // request한 resource가 성공적으로 생성되었으며
    // 저장된 Blog 글 정보를 response Object에 담아서 전송한다.
    // response code로 201, 즉, Create를 response 하고 Table에 저장된 Object를 반환한다.
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(savedArticle);
  }

  //[6.4] -> [6.4.2] -> 2단계: Blog 글 전체 조회 Method()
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
  // 1단계(?): AddResponse.java DTO - 02 사용
  // 2단계: findArticle() 추가
  @GetMapping("/api/articles/{id}")
  public ResponseEntity<ArticleResponse> findArticle(@PathVariable Long id) {
    Article article = blogService.findById(id);
    return ResponseEntity.ok()
        .body(new ArticleResponse(article));
  }

  // 블로그 글 삭제 기능 추가
  @DeleteMapping("/api/article/{id}") // (id) → {id} 로 수정
  public ResponseEntity<Void> deleteArticle(@PathVariable("id") Long id) {
    blogService.delete(id);
    return ResponseEntity.ok()
        .build();
  }
}
