package com.smartcampus.controller;
import com.smartcampus.dto.LoginRequest;
import com.smartcampus.model.User;
import com.smartcampus.security.JwtUtil;
import com.smartcampus.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        var user = userService.getUserByUsername(req.getUsername());
        if (user.isPresent() && user.get().isActive() && userService.validatePassword(user.get(), req.getPassword())) {
            String token = jwtUtil.generateToken(user.get().getUsername(), user.get().getRole().toString());
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Login successful",
                "token", token,
                "username", user.get().getUsername(),
                "role", user.get().getRole()
            ));
        }
        return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Invalid credentials"));
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }
}
