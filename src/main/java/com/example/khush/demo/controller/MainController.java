package com.example.khush.demo.controller;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MainController {

    @GetMapping("/private")
    public String privateApi(OAuth2AuthenticationToken token) {
        return "This API is private. Welcome "+ token.getPrincipal().getAttribute("email");
    }

    @GetMapping("/public")
    public String publicApi() {
        return "This API is public";
    }

}
