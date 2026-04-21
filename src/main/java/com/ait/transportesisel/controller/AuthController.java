package com.ait.transportesisel.controller;

import com.ait.transportesisel.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestParam String username) {
        // se valida contra BD, por ahora generamos token directo
        return jwtUtil.generateToken(username);
    }
}
