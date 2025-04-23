package org.smart03.project01.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter

//{4}-(1) - 2 단계: Blog 글 수정을 위한 DTO작성
public class UpdateArticleRequest {
  private String title;
  private String content;
}
