package org.example.jobportalsystem.service.security;

import org.example.jobportalsystem.dto.security.AuthResponse;
import org.example.jobportalsystem.dto.security.LoginDTO;
import org.example.jobportalsystem.dto.security.RegisterDTO;

public interface AuthService {
    AuthResponse register(RegisterDTO request);
    AuthResponse login(LoginDTO request);
}