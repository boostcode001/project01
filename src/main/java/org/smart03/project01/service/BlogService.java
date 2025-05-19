package org.smart03.project01.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.smart03.project01.Repository.BlogRepository;
import org.smart03.project01.domain.Article;
import org.smart03.project01.dto.AddArticleListRequest;
import org.smart03.project01.dto.UpdateArticleRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
// @Service Annotation은 해당 Class를 Bean으로 Servlet Container에 등록해준다.
@Service
public class BlogService {

  // @Autowired
  private final BlogRepository blogRepository;

  //p.136[6.3.1] 1단계: DTO 작성 -> AddArticleListRequest.java

  //[6.3.1] 2단계
  public Article save(AddArticleListRequest request){
    return blogRepository.save(request.toEntity());
  }

  //[2-1]Blog 전체 조회: p.146 [6.4] -> [6.4.1] : 1 단계: findAll()
  public List<Article> findAll(){
    return blogRepository.findAll();
  }

  //[2-2] Blog 한건 조회: 1 단계
  //(중간고사 문제: 6) Optional<T>에 대하여 기술하시오.
  //예상치 못한 예를 제공되 메소드로 간단히 회피 즉 NULL값으로 발생할 수 있는 예외를 처리('<T>'는 Type의 약자)
  public Article findById(long id){
    return blogRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("ID가 존재하지 않습니다." + id));
  }
  //{3} Blog 글 삭제 (DELETE)
  public void delete(long id){
    blogRepository.deleteById(id);
  }

  //{4} Blog 글 수정 (UPDATE)
  @Transactional
  public Article update(long id, UpdateArticleRequest request){
    Article article = blogRepository.findById(id)
        .orElseThrow(()-> new IllegalArgumentException("id가 존재하지 않습니다."+id));

    article.update(request.getTitle(), request.getContent());

    return article;
  }

}
