package com.example.bedrock.controller


import com.example.bedrock.repository.RequestData
import com.example.bedrock.service.ServiceHandler
import com.fasterxml.jackson.databind.ObjectMapper
import org.springframework.ai.chat.client.ChatClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import software.amazon.awssdk.core.SdkBytes
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelRequest

@RestController
class Controller (
   private val builder: ChatClient.Builder,
    private val handler: ServiceHandler
) {
    @PostMapping("/chat")
    fun chat(@RequestBody body: RequestData): String{
        val chatClient = builder.build()
        val bedrockClient = BedrockRuntimeClient.builder()
            .region(Region.US_EAST_1)
            .build()

        body.abstrackEmbedding = handler.generateEmbedding(body.abstrack, bedrockClient)
        body.requestEmbedding = handler.generateEmbedding(body.request, bedrockClient)

        handler.createData(body)
        return chatClient.prompt().user("今日の気分は？").call().content() ?: ""
    }

    @PostMapping("/embed-test")
    fun test(@RequestBody body: RequestData): String {
        val bedrockClient = BedrockRuntimeClient.builder()
            .region(Region.US_EAST_1)
            .build()
        return handler.generateEmbedding(body.request, bedrockClient).toString()
    }
}


