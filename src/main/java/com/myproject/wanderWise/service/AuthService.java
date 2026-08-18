package com.myproject.wanderWise.service;
import com.myproject.wanderWise.dto.RegisterRequest;
import com.myproject.wanderWise.entity.User;
import com.myproject.wanderWise.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.myproject.wanderWise.dto.loginRequest;

@Service
public class AuthService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder PasswordEncoder;
    private final JwtService jwtService;
    public AuthService(UserRepository userRepository, PasswordEncoder PasswordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.PasswordEncoder = PasswordEncoder;
        this.jwtService = jwtService;
    }
    public User register(RegisterRequest request){
        User user = new User();
        user.setUsername(request.getUsername());
        String hashedPassword = PasswordEncoder.encode(request.getPassword());
        user.setPassword(hashedPassword);
        return userRepository.save(user);
    }
    
    public String login(loginRequest request){
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!PasswordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        return jwtService.generateToken(user.getUsername());
    }
}
