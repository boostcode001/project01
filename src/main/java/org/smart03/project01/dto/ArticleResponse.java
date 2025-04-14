package org.smart03.project01.dto;

import lombok.Getter;
import org.smart03.project01.domain.Article;

//[6.4] -> [6.4.2] -> 1단계 :
@Getter
public class ArticleResponse {

  private final String title;
  private final String content;

  public ArticleResponse(Article article) {
    this.title = article.getTitle();
    this.content = article.getContent();
  }
}
