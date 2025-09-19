package test.app.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import test.app.model.Article
import java.util.UUID

@Repository
interface ArticleDao : JpaRepository<ArticleEntity, UUID>{
}