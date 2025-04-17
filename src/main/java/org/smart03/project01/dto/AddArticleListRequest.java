  package org.smart03.project01.dto;

  //[6.3]-> [6.3.1] 1단계:DTO-01
  //Service Tier에서 request 받을 object를 생성하는 코드(Control->Service)

  import lombok.AllArgsConstructor;
  import lombok.Getter;
  import lombok.NoArgsConstructor;
  import org.smart03.project01.domain.Article;

  @AllArgsConstructor
  @NoArgsConstructor
  @Getter

  public class AddArticleListRequest {
    private String title;
    private String content;
    /*
  Builder Pattern을 사용하여 DTO를 Entity로 만들어 주는 Method 작성.
  이 method는 Blog 글을 추가할 때 저장할 Entity로 변환(Mapping)하는 용도이다.
   */
    public Article toEntity() {
      return Article.builder()
          .title(title)
          .content(content)
          .build();
      }
    }
