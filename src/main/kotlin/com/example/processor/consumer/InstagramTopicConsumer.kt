package com.example.processor.consumer

import com.example.processor.model.InstagramTopicEvents
import com.example.processor.model.TopicEntity
import com.example.processor.repository.TopicRepository
import com.example.processor.repository.findByExternalId
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component
import tools.jackson.databind.ObjectMapper

@Component
class InstagramTopicConsumer(
    private val topicRepository: TopicRepository,
    private val objectMapper: ObjectMapper
) {

    @KafkaListener(
        topics = ["social.instagram.trends"],
        groupId = "processor-group-new"  // NEW GROUP!
    )
    fun consume(topic: String, value: String) {  // Both STRING!
        println("🚀 RAW KAFKA: $value")

        try {
            val json = objectMapper.readTree(value)
            val topicId = json["topicId"]?.asText() ?: json["id"]?.asText() ?: "unknown"
            val name = json["name"].asText()
            val hashtag = json["hashtag"].asText()
            val postCount = json["postCount"].asInt(0)

            println("✅ PARSED: $name (#$hashtag, $postCount posts)")

            val entity = TopicEntity(
                externalId = topicId,
                name = name,
                hashtag = hashtag,
                postCount = postCount
            )
            topicRepository.save(entity)
            println("💾 DB SAVED: $name")

        } catch (e: Exception) {
            println("❌ ERROR: ${e.message}")
            println("RAW: $value")
        }
    }
}