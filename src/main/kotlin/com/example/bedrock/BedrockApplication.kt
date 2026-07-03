package com.example.bedrock

import org.springframework.ai.chat.client.ChatClient
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.annotation.Bean
import org.springframework.boot.runApplication

@SpringBootApplication
class DemoApplication {

	@Bean
	fun runner(builder: ChatClient.Builder) = CommandLineRunner {

		val chatClient = builder.build()

		val answer = chatClient.prompt()
			.user("以下の内容から関連する部署を洗い出して→私はサービス部の改善Gの人とやり取りをした")
			.call()
			.content()

		println("AI:")
		println(answer)
	}

}

fun main(args: Array<String>) {
	runApplication<DemoApplication>(*args)
}