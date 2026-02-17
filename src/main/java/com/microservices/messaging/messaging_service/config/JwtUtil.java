//package com.microservices.messaging.messaging_service.config;
//
//import com.microservices.messaging.messaging_service.exception.MessageServiceException;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.ExpiredJwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.stereotype.Component;
//
//import java.nio.charset.StandardCharsets;
//import java.security.Key;
//
//@Component
//public class JwtUtil {
//    private final String secretKey = "d43a7fb19ce5026da811c34f9b7e5a2df093b6c147e82a109f55a2d36e44b70c";
//    private Key key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
//
//    public String getUsername(String token) {
//        return getClaims(token).getSubject();
//    }
//
//    public boolean validateJwt(String token) {
//        try {
//            Jwts.parserBuilder()
//                    .setSigningKey(key)
//                    .build()
//                    .parseClaimsJws(token);
//            return true;
//        } catch (ExpiredJwtException e) {
//            throw new MessageServiceException("JWT EXPIRED");
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    private Claims getClaims(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//}
