package com.trackanywhere.personaltracker.servicesimpl;

import com.trackanywhere.personaltracker.model.LoginUserRequestDTO;
import com.trackanywhere.personaltracker.model.LoginUserResponseDTO;
import com.trackanywhere.personaltracker.security.JwtService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;


@Service
public class LoginService {

    private final static Logger LOGGER =  LoggerFactory.getLogger(LoginService.class);

    @Autowired
    UserDetailsService userService;

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private JwtService jwtService;

    public LoginUserResponseDTO loginUser(LoginUserRequestDTO loginUserRequestDTO){
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(loginUserRequestDTO.getEmail(), loginUserRequestDTO.getPassword());
        manager.authenticate(authentication);

        UserDetails userDetails = userService.loadUserByUsername(loginUserRequestDTO.getEmail());
        LOGGER.info("Authenticated User ....");

        LoginUserResponseDTO loginUserResponseDTO = new LoginUserResponseDTO();

        loginUserResponseDTO.setAccessToken(jwtService.generateToken(userDetails));

        return loginUserResponseDTO;
    }
}
