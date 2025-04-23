package org.smart03.project01.dto;

import lombok.Getter;
import org.smart03.project01.domain.Article;

//[6.4] -> [6.4.2] -> 1단계 : 응답을 위한 DTO
// 해당 필드를 가지는 클래스를 만든 후 엔티티를 인수로 받는 생성자 추가
@Getter
public class ArticleResponse {

  private final String title;
  private final String content;

  public ArticleResponse(Article article) {
    this.title = article.getTitle();
    this.content = article.getContent();
  }
}
