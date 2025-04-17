package org.smart03.project01.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@EntityListeners(AuditingEntityListener.class)
// p.131 [6.2] -> [6.2.2]
@NoArgsConstructor(access = AccessLevel.PROTECTED) // Default Constructor
//@AllArgsConstructor // constructor
@Getter
@Entity // Entity로 지정하는 Annotation


public class Article {

  @Id
  // PK가 자동 1씩 증가
  @GeneratedValue(strategy= GenerationType.IDENTITY)

  @Column(name="id", updatable = false)
  private Long id;

  @Column(name="title", nullable=false)
  private String title;

  @Column(name="content", nullable=false)
  private String content;

  //p.132 [6.6.2] 1단계 : Builder Pattern으로 object 생성
  @Builder
  public Article(String title, String content) {
    this.title = title;
    this.content = content;
  }

  //{4}-(1)Blog 글을 수정하는 method
  public void update(String title, String content) {
    this.title = title;
    this.content = content;
  }

  @CreatedDate
  @Column(name="created_at")
  private LocalDateTime createdAt;

  @LastModifiedDate
  @Column(name="updated_at")
  private LocalDateTime updatedAt;
}
