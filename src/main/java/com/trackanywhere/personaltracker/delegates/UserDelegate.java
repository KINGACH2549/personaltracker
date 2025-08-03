package com.trackanywhere.personaltracker.delegates;


import com.trackanywhere.personaltracker.api.UsersApiDelegate;
import com.trackanywhere.personaltracker.model.UpdateUserDetailsRequestDTO;
import com.trackanywhere.personaltracker.model.UserRequestDTO;
import com.trackanywhere.personaltracker.model.UserResponseDTO;
import com.trackanywhere.personaltracker.services.IUserService;
import com.trackanywhere.personaltracker.utils.ETagGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ETag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;


@Service
public class UserDelegate implements UsersApiDelegate {

    private final static Logger LOGGER =  LoggerFactory.getLogger(UserDelegate.class);


    private  IUserService userService;

    @Autowired
    public UserDelegate(IUserService userService){
       this.userService = userService;
    }


    @Override
    public ResponseEntity<UserResponseDTO> createUser(String contentType,
               String accept,
               UserRequestDTO userRequestDTO,
               String acceptEncoding,
               String contentEncoding,
               String contentLanguage) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userRequestDTO));
    }

    @Override
    public ResponseEntity<UserResponseDTO> getUser(String userId,
                                                   String accept,
                                                   String acceptEncoding,
                                                   String ifNoneMatch,
                                                   String acceptLanguage) {
            UserResponseDTO userData = userService.getUserDetails(userId);

            return ResponseEntity.ok().eTag(getETag(userData)).body(userData);

    }


    @Override
    public ResponseEntity<UserResponseDTO> updateUser(String userId,
                                                      String contentType,
                                                      String accept,
                                                      String ifMatch,
                                                      UpdateUserDetailsRequestDTO updateUserDetailsRequestDTO,
                                                      String acceptEncoding,
                                                      String contentEncoding,
                                                      String contentLanguage){


        checkETags(userId,ifMatch);
        // Invalidate cache (future-scope)
        // generate new E-Tag
        UserResponseDTO userData = userService.updateUserDetails(updateUserDetailsRequestDTO,userId);
        return ResponseEntity.ok().eTag(getETag(userData)).body(userData);
    }


    @Override
    public ResponseEntity<Void> deleteUser(String userId,
                                           String ifMatch){
        checkETags(userId,ifMatch);
        userService.deleteUserDetails(userId);
        return ResponseEntity.noContent().build();
    }

    private void checkETags(String userId,String ifMatch) {
        LOGGER.info("Checking If-Match header value");
        UserResponseDTO userData = userService.getUserDetails(userId);
        ETag currentEtag = ETagGenerator.generateETag(userData);
        ETag requestEtag = ETag.create(ifMatch.replace("\"",""));
        if(currentEtag==null || !currentEtag.compare(requestEtag,true)){
            throw new RuntimeException("Pre-condition failed");
        }
    }

    private String getETag(UserResponseDTO userResponseDTO){
        LOGGER.trace("Generating E-Tag for current state of resource id {} :",userResponseDTO);
        return Objects.requireNonNull(ETagGenerator.generateETag(userResponseDTO)).formattedTag();
    }

}
