package com.trackanywhere.personaltracker.delegates;

import com.trackanywhere.personaltracker.api.LoginApiDelegate;
import com.trackanywhere.personaltracker.model.LoginUserRequestDTO;
import com.trackanywhere.personaltracker.model.LoginUserResponseDTO;

import com.trackanywhere.personaltracker.servicesimpl.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.stereotype.Service;



@Service
public class LoginDelegate implements LoginApiDelegate {

    @Autowired
    LoginService loginService;

    @Override
    public ResponseEntity<LoginUserResponseDTO> login(LoginUserRequestDTO loginUserRequestDTO) {

        return ResponseEntity.ok(loginService.loginUser(loginUserRequestDTO));
    }
}
