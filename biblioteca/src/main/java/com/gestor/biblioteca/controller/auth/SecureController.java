package com.gestor.bibliotecaPRO.controller.auth;

import com.gestor.bibliotecaPRO.security.JwtUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/library/books")
public class SecureController {

    @GetMapping("/test")
    public String test(@RequestHeader("Authorization") String token) {
        String tokenTrue = token.replace("Bearer ", "");
        String user = JwtUtil.getUsername(tokenTrue);

        return "Access granted to: " + user;
    }
}
