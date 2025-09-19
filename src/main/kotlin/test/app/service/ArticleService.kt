package test.app.service

import org.springframework.stereotype.Service
import test.app.model.Article
import test.app.repository.ArticleDao
import test.app.repository.ArticleEntity
import java.util.Optional
import java.util.UUID

@Service
class ArticleService(val repository: ArticleDao) {

    fun storeArticle(article: Article) {
        repository.save<ArticleEntity>(ArticleEntity(title = article.title, content = article.content))
    }

    fun updateArticle(article: Article) {
        if (repository.existsById(article.id)) {
            repository.save<ArticleEntity>(ArticleEntity(article.id, article.title, article.content))
        }
    }

    fun getAllArticles(): List<Article> {
        return repository.findAll().stream().map { entity -> Article(entity.id, entity.title, entity.content, entity.createdAt) }.toList()
    }

    fun getArticle(id: UUID): Optional<Article> {
        return repository.findById(id).map { entity -> Article(entity.id, entity.title, entity.content, entity.createdAt) }
    }

    fun deleteArticle(id: UUID) {
        repository.deleteById(id)
    }
}