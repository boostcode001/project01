package org.smart03.project01.controller;

import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;
import org.smart03.project01.Repository.BlogRepository;
import org.smart03.project01.domain.Article;
import org.smart03.project01.dto.AddArticleListRequest;
import org.smart03.project01.dto.ArticleResponse;
import org.smart03.project01.service.BlogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
//@Rest
@RestController
//HTTP response로 Object data를 JSON(Serialization) 형식으로 반환한다.
public class BlogController {
  private final BlogRepository blogRepository;
  private final BlogService blogService; // Constructor Dependency Inject

  public BlogController(BlogRepository blogRepository, BlogService blogService) {
    this.blogRepository = blogRepository;
    this.blogService = blogService;
  }

  //[6.3.2]:1단계 : Blog 글 추가 Method() 작성
  @PostMapping()
  // HTTP protocol 학습(중간고사: 문제4)
  //ResponseEntity를 학습하세요 (중간고사: 문제3)
  public  ResponseEntity<Article> addArticle(@RequestBody AddArticleListRequest request) {

  }

  //p.151[6-5] -> [6.5.1]
  //1 단계(?):AddResponse.java DTO - 02 사용
  //2 단계:findArticle() 추가
  @GetMapping("/api/articles/{id}")
  public  ResponseEntity<ArticleResponse> findArticle(@PathVariable int id){
      Article article = blogService.findById(id);
      return ResponseEntity.ok()
          .body(new ArticleResponse(article));
  }


  @DeleteMapping("/api/article/(id)")
  public  ResponseEntity<Void> deleteArticle(@PathVariable("id")long id){
    blogService.delete(id);
    return ResponseEntity.ok()
        .build();
  }

}
