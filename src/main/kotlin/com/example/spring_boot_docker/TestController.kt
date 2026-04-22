package com.example.spring_boot_docker

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt

@RestController
class TestController {

    @GetMapping("/api/test")
    fun testResponse(): String {
        return "Hello, this is the test message!"
    }
}