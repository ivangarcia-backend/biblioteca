package com.gestor.bibliotecaPRO.controller.auth;


import com.gestor.bibliotecaPRO.security.JwtUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String user, @RequestParam String pass) {
        if ("admin".equals(user) && "1234".equals(pass)) {
            String token = JwtUtil.generateToken(user, "ADMIN");
            return Map.of("token", token);
        } else if ("user".equals(user) && "1234".equals(pass)) {
            String token = JwtUtil.generateToken(user, "USER");
            return Map.of("token", token);
        }
        return Map.of("error", "Invalid credentials");
    }
}
