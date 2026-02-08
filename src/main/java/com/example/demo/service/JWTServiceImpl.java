package com.example.demo.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class JWTServiceImpl implements JWTService {

  private String secretkey = "";

  public JWTServiceImpl() throws NoSuchAlgorithmException {
    KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256");
    SecretKey secretKey2 = keyGenerator.generateKey();
    secretkey = Base64.getEncoder().encodeToString(secretKey2.getEncoded());
  }


  @Override
  public String extractUsername(String jwtToken) {
    return extractClaims(jwtToken, Claims::getSubject);
  }

  @Override
  public boolean isValidated(String jwtToken, UserDetails userDetails) {
    final String username = extractUsername(jwtToken);
    return (username.equals(userDetails.getUsername()) && !isTokenExpired(jwtToken));
  }

  private boolean isTokenExpired(String jwtToken){
    return extractExpiration(jwtToken).before(new Date());
  }

  private Date extractExpiration(String jwtToken) {
    return extractClaims(jwtToken, Claims::getExpiration);
  }


  private <T> T extractClaims(String jwtToken, Function<Claims, T> claimResolver) {
    final Claims claims = extractAllClaims(jwtToken);
    return claimResolver.apply(claims);
  }

  private Claims extractAllClaims(String jwtToken) {
    return Jwts.parser()
        .verifyWith(getKey())
        .build()
        .parseSignedClaims(jwtToken)
        .getPayload();
  }

  @Override
  public String generateToken(String username) {
    Map<String, Object> claims = new HashMap<>();

    return Jwts.builder()
        .claims()
        .add(claims)
        .subject(username)
        .issuedAt(new Date(System.currentTimeMillis()))
        .expiration(new Date(System.currentTimeMillis() + 5 * 60 * 1000))
        .and()
        .signWith(getKey())
        .compact();
  }

  private SecretKey getKey() {
    byte[] keyValue = Decoders.BASE64.decode(secretkey);
    return Keys.hmacShaKeyFor(keyValue);
  }
}
