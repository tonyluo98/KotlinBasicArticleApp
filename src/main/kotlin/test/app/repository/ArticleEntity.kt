package test.app.repository

import jakarta.persistence.Entity
import jakarta.persistence.Id
import java.time.LocalDateTime
import java.util.UUID

@Entity
class ArticleEntity(
    @Id
    val id: UUID= UUID.randomUUID(),
    val title: String,
    val content: String,
    val createdAt: LocalDateTime = LocalDateTime.now(),
)
