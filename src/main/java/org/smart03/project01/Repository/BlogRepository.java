package org.smart03.project01.Repository;


import org.smart03.project01.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;




public interface BlogRepository extends JpaRepository<Article,Long> {
}
