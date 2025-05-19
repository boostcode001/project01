package org.smart03.project01.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import org.smart03.project01.domain.Article;

import java.time.LocalDateTime;

@NoArgsConstructor// 디폴트 컨스트럭스
@Getter

public class ArticleViewResponse {
  private Long id;
  private String title;
  private String content;
  private LocalDateTime createdAt;

  public ArticleViewResponse(Article article) {
    this.id = article.getId();
    this.title = article.getTitle();
    this.content = article.getContent();
    this.createdAt = article.getCreatedAt();
  }
}
