package com.example.spring_boot_docker

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt

@RestController
class HelloController {

    @GetMapping("/api/hello")
    fun hello(@AuthenticationPrincipal jwt: Jwt): Map<String, Any> {
        return mapOf(
            "message" to "Hello, secured world!",
            "subject" to jwt.subject,
            "claims" to jwt.claims
        )
    }
}