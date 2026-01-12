package com.example.processor.model

import jakarta.persistence.*

@Entity
@Table(name = "posts")
data class PostEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val topicId: Long,
    val content: String
)