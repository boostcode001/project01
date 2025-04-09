package org.smart03.project01.service;

import lombok.RequiredArgsConstructor;
import org.smart03.project01.Repository.BlogRepository;
import org.smart03.project01.domain.Article;
import org.smart03.project01.dto.AddArticleListRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor

@Service
public class BlogService {

 // @Autowired
  private final BlogRepository blogRepository;

  //p.136[6.3.1] 1단계: DTO 작성 -> AddArticleListRequest.java

  //[6.3.1] 2단계
  public Article save(AddArticleListRequest request){
    return blogRepository.save(request.toEntity());
  }
  // p.146 [6.4] -> [6.4.1] : 1 단계: findAll()
  public List<Article> findAll(){
    return blogRepository.findAll();
  }
}
