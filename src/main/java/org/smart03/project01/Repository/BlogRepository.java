package org.smart03.project01.Repository;


import org.smart03.project01.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//클래스를 상속받을때 엔티티 Article 과 기본키 타입 long을 인수로 넣으면 JpaRepository에서 제공하는 여러 메서드를 사용가능
@Repository
public interface BlogRepository extends JpaRepository<Article,Long> {
}
