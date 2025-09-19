package test.app.model

import java.time.LocalDateTime
import java.util.UUID

data class Article(
    val id: UUID = UUID.randomUUID(),
    val title: String,
    val content: String,
    val createdAt: LocalDateTime = LocalDateTime.now(),
)
