package com.logiCoy.ecommerce.controller.rest;

import com.logiCoy.ecommerce.dto.request.LoginRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req, HttpServletRequest request) throws Exception {
        request.login(req.getUsername(), req.getPassword());
        return "Login Successful";
    }
}
