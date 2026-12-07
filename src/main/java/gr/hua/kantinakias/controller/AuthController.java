package gr.hua.kantinakias.controller;

import gr.hua.kantinakias.dto.auth.AuthResponse;
import gr.hua.kantinakias.dto.auth.AuthenticatedUserResponse;
import gr.hua.kantinakias.dto.auth.LoginRequest;
import gr.hua.kantinakias.dto.auth.RegisterRequest;
import gr.hua.kantinakias.entity.User;
import gr.hua.kantinakias.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse(authService.register(request)));
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return new AuthResponse(authService.login(request));
    }

    @GetMapping("/me")
    public AuthenticatedUserResponse authenticatedUser(@AuthenticationPrincipal User user) {
        return new AuthenticatedUserResponse(user.getEmail(), user.getRole());
    }
}
