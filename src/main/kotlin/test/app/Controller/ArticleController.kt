package test.app.Controller

import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import test.app.model.Article
import test.app.service.ArticleService
import java.util.Optional
import java.util.UUID

@RestController
@RequestMapping("/api/v1")
class ArticleController(val service: ArticleService) {

    @GetMapping("article/v1")
    fun getArticlesV1() = service.getAllArticles()

    @GetMapping("article/v2")
    fun getArticlesV2(): List<Article> {
        return service.getAllArticles()
    }

    @GetMapping("article/{id}")
    fun getArticleById(@PathVariable id: UUID): Optional<Article> {
        return service.getArticle(id)
    }

    @PostMapping("article")
    fun createArticle(@RequestBody article: Article) {
        service.storeArticle(article)
    }

    @PutMapping("update")
    fun updateArticle(@RequestBody article: Article) {
        service.updateArticle(article)
    }

    @DeleteMapping("{id}")
    fun deleteArticle(@PathVariable id: UUID) {
        service.deleteArticle(id)
    }
}