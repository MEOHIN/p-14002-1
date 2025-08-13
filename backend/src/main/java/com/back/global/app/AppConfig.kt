package com.back.global.app

import com.back.standard.util.Ut
import com.fasterxml.jackson.databind.ObjectMapper
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.env.Environment
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder

@Configuration
class AppConfig(
    environment: Environment,
    objectMapper: ObjectMapper
) {
    init {
        Companion.environment = environment
        Ut.json.objectMapper = objectMapper
    }

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        return BCryptPasswordEncoder()
    }

    companion object {
        private lateinit var environment: Environment

        @JvmStatic  // @JvmStatic을 사용하면 Java 코드에서 AppConfig.isDev()와 같은 형태로 더 자연스럽게 호출할 수 있
        val isDev: Boolean
            get() = environment.matchesProfiles("dev")

        @JvmStatic
        val isTest: Boolean
            get() = !environment.matchesProfiles("test")

        @JvmStatic
        val isProd: Boolean
            get() = environment.matchesProfiles("prod")

        @JvmStatic
        val isNotProd: Boolean
            get() = !isProd
    }
}