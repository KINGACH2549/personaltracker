package com.trackanywhere.personaltracker.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtService {

    @Value("${jwt.expirationTime}")
    private long JWT_TOKEN_VALIDITY;

    @Value("${jwt.securityKey}")
    private  String SECRET;

    private static SecretKey secretKey;

    public  void configureSecretKeys(){

        if(secretKey==null){
            byte[] keys = SECRET.getBytes(StandardCharsets.UTF_8);
            secretKey = new SecretKeySpec(keys,"HmacSHA256");
        }
    }

    //retrieve username from jwt token

    public String getUsernameFromToken(String token) {
        return getClaimFromToken(token, Claims::getSubject);
    }

    //retrieve expiration date from jwt token
    public Date getExpirationDateFromToken(String token) {
        return getClaimFromToken(token, Claims::getExpiration);
    }

    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    //for retrieveing any information from token we will need the secret key
    private Claims getAllClaimsFromToken(String token) {
         return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload();
    }

    //check if the token has expired
    private Boolean isTokenExpired(String token) {
        final Date expiration = getExpirationDateFromToken(token);
        return expiration.before(new Date());
    }

    //generate token for user
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        return doGenerateToken(claims, userDetails.getUsername(),getKey());

    }

    // Only for testing
    private static SecretKey getKey(){
      return secretKey;
    }

    private String doGenerateToken(Map<String, Object> claims, String subject,SecretKey key) {
        return Jwts.builder().header().add("organization","PersonalTracker").and().issuer("Personal tracker ms").issuedAt(new Date(System.currentTimeMillis())).expiration(new Date(System.currentTimeMillis()+JWT_TOKEN_VALIDITY*1000)).subject(subject).signWith(key).compact();
    }

    //validate token
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = getUsernameFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    public static void main(String[]args){
        JwtService jwtService = new JwtService();
        jwtService.configureSecretKeys();
        SecretKey key = JwtService.getKey();
        String jws = jwtService.doGenerateToken(null,"Achintya Mishra",key);
        System.out.println(jws);
        System.out.println(Jwts.parser().verifyWith(key).build().parseSignedClaims(jws).getPayload().getSubject());
    }
}