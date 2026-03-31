package com.Zest_Company_Project.Service;

import com.Zest_Company_Project.Entity.RefreshToken;
import com.Zest_Company_Project.Entity.User;
import com.Zest_Company_Project.Repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;



    public RefreshToken createRefreshToken(User user){

        RefreshToken refreshToken =
                refreshTokenRepository.findByUser(user)
                        .orElse(new RefreshToken());

        refreshToken.setUser(user);
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpiryDate(Instant.now().plusSeconds(604800)); // 7 days

        return refreshTokenRepository.save(refreshToken);
    }


}
