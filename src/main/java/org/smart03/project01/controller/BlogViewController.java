package org.smart03.project01.controller;

import lombok.RequiredArgsConstructor;
import org.smart03.project01.domain.Article;
import org.smart03.project01.dto.ArticleListViewResponse;
import org.smart03.project01.dto.ArticleViewResponse;
import org.smart03.project01.service.BlogService;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class BlogViewController {
  private final BlogService blogService;

  //[7-2] Blog 글 목록 view 구현
  @GetMapping("/articles")
  public String getArticle(Model model) {
    List<ArticleListViewResponse> articles = blogService.findAll()
        .stream()
        .map(ArticleListViewResponse::new)
        .toList();
    model.addAttribute("articles", articles);
    return "articleList";
  }
  //[7-3]Blog 글 한건 목록 view 구현
  @GetMapping("/articles/{id}")
  public String getArticle(@PathVariable(value = "id",required = false) Long id, Model model) {
    Article article = blogService.findById(id);
    model.addAttribute("article",new ArticleViewResponse(article));

    return "article";
  }
  //다음 구현은 article.js에서 js로 구현
//[7-5]Blog 글 생성 구현(INSERT/UPDATE)
  @GetMapping("/new-article")
  public String newArticle(@RequestParam(value = "id",required = false) Long id, Model model) {
    if (id == null) { //생성
      model.addAttribute("article", new ArticleViewResponse());
    }else{ //수정
      Article article = blogService.findById(id);
      model.addAttribute("article",new ArticleViewResponse(article));
    }
    return "newArticle";
  }
}

