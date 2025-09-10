package com.thetechgeeks.Service;

import com.thetechgeeks.DTO.LoginRequest;
import com.thetechgeeks.DTO.SignupRequest;
import com.thetechgeeks.Entitiy.UserDetail;
import com.thetechgeeks.Entitiy.UserSecret;
import com.thetechgeeks.Repository.UserDetailRepository;
import com.thetechgeeks.Repository.UserSecretRepository;
import com.thetechgeeks.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserDetailRepository userRepo;

    @Autowired
    private UserSecretRepository secretRepo;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String signup(SignupRequest req) {
        if (userRepo.findByEmail(req.email).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        if (userRepo.findByUsername(req.email).isPresent()) {
            throw new RuntimeException("UserName already registered");
        }

        UserDetail user = new UserDetail();
        user.setUsername(req.username);
        user.setUsertype(req.usertype);
        user.setPhoneNumber(req.phoneNumber);
        user.setEmail(req.email);
        user.setCity(req.city);
        user.setCountryCode(req.countryCode);
        user.setAccountstatus(req.accountstatus);
        user.setDisplayname(req.displayname);
        user.setDescription(req.description);

        user = userRepo.save(user);

        UserSecret secret = new UserSecret();
        secret.setUser(user);
        secret.setPassword(passwordEncoder.encode(req.password));

        secretRepo.save(secret);

        // ✅ Generate token using accountId instead of email
        return jwtUtil.generateToken(user.getAccountId());
    }

    public String login(LoginRequest req) {
        UserDetail user = userRepo.findByEmail(req.email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserSecret secret = secretRepo.findById(user.getAccountId())
                .orElseThrow(() -> new RuntimeException("Secret not found"));

        if (!passwordEncoder.matches(req.password, secret.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // ✅ Generate token using accountId
        return jwtUtil.generateToken(user.getAccountId());
    }

    public boolean username_available(String name)
    {
        if(userRepo.findByUsername(name).isPresent())
        {
            return true;
        }
        return false;
    }

}
