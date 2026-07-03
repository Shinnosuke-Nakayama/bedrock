package com.example.bedrock.service

import com.example.bedrock.repository.RequestData
import com.fasterxml.jackson.databind.ObjectMapper
import com.pgvector.PGvector
import software.amazon.awssdk.core.SdkBytes
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelRequest
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient

interface ServiceHandler {
    fun createData (reqData: RequestData)
    fun generateEmbedding(text: String? = null, bedrockClient: BedrockRuntimeClient): List<Float> {
        val requestJson = """ { "inputText": "$text" } """.trimIndent()
        val request = InvokeModelRequest.builder()
            .modelId("amazon.titan-embed-text-v1")
            .contentType("application/json")
            .accept("application/json")
            .body(SdkBytes.fromUtf8String(requestJson))
            .build()
        val response = bedrockClient.invokeModel(request)
    val json = response.body().asUtf8String()
    return ObjectMapper()
        .readTree(json)["embedding"]
        .map { it.asDouble().toFloat() }
    }
}