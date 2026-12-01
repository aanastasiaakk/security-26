/**
 * @author Anastasiia Klyvchuk
 * @project security-26
 * @date 01.12.2026
 */
package chnu.edu.security26.jwt;

import chnu.edu.security26.user.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class JwtService {

    // Секретний ключ (мінімум 256 біт для HS384/HS256). Для навчального проєкту
    // зберігаємо прямо в коді, у реальному застосунку це має бути змінна оточення.
    private static final String SECRET_KEY =
            "a-string-secret-at-least-256-bits-longaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

    private static final long EXPIRATION_TIME_MS = 1000 * 60 * 60 * 24; // 24 години

    public String generateToken(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("fullName", user.getFullName());
        claims.put("authorities", user.getAuthorities().stream()
                .map(Object::toString)
                .collect(Collectors.toList()));

        return Jwts.builder()
                .claims(claims)
                .subject(user.getEmail())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME_MS))
                .signWith(getSigningKey(), Jwts.SIG.HS384)
                .compact();
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }
}
