package com.example.processor.repository

import com.example.processor.model.TopicEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TopicRepository : JpaRepository<TopicEntity, Long> {
    fun findTop10ByOrderByPostCountDesc(): List<TopicEntity>
}
fun TopicRepository.findByExternalId(externalId: String): TopicEntity? {
    return findAll().find { it.externalId == externalId }
}