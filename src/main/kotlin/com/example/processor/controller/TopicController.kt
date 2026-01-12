package com.example.processor.controller

import com.example.processor.model.TopicEntity
import com.example.processor.repository.TopicRepository
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/topics")
class TopicController(private val topicRepository: TopicRepository) {

    @GetMapping("/top")
    fun getTopTopics(): List<TopicEntity> =
        topicRepository.findTop10ByOrderByPostCountDesc()
}
