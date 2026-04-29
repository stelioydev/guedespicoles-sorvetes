package br.com.guedes.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.guedes.dto.LoginRequest;
import br.com.guedes.dto.LoginResponse;
import br.com.guedes.service.AuthService;
import jakarta.validation.Valid;

/**
 * Controller responsável pela autenticação do administrador.
 *
 * Recebe email e senha e retorna os dados do usuário autenticado.
 */

@RestController
@RequestMapping("/api/auth")
@Validated
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
