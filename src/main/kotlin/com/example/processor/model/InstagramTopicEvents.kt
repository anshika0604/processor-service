package com.example.processor.model

data class InstagramTopicEvents(
    val topicId: String,
    val name: String,
    val hashtag: String,
    val postCount: Int
)