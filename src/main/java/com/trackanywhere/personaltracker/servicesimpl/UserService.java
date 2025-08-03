package com.trackanywhere.personaltracker.servicesimpl;

import com.trackanywhere.personaltracker.mappers.IUserMapper;
import com.trackanywhere.personaltracker.model.UpdateUserDetailsRequestDTO;
import com.trackanywhere.personaltracker.model.UserRequestDTO;
import com.trackanywhere.personaltracker.model.UserResponseDTO;
import com.trackanywhere.personaltracker.models.User;
import com.trackanywhere.personaltracker.repositories.IUserRepository;
import com.trackanywhere.personaltracker.services.IUserService;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements IUserService, UserDetailsService {

    private final static Logger LOGGER =  LoggerFactory.getLogger(UserService.class);

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IUserMapper userMapper;



    private User findUserByEmail(String email){
        Optional<User> user = userRepository.findUserByEmail(email);
        if(user.isEmpty()) {
            LOGGER.error("User with email {} not found ", email);
            throw new EntityNotFoundException("User not found");
        }
        return user.get();
    }

    private User findUserById(String userId){
        Optional<User> user = userRepository.findById(Integer.valueOf(userId));
        if(user.isEmpty()) {
            LOGGER.error("User with userId {} not found ", userId);
            throw new EntityNotFoundException("User not found");
        }
        return user.get();
    }

    @Override
    public UserResponseDTO createUser(UserRequestDTO user) {

        LOGGER.info("Adding user data :");
        LOGGER.trace("User Creation request {}",user);
        User userData = userRepository.save(userMapper.userRequestToUser(user));
        LOGGER.info("User Data added");
        LOGGER.trace("User data {}",userData);
        return userMapper.userToUserResponse(userData);
    }

    @Override
    public UserResponseDTO getUserDetails(String userId){
        UserResponseDTO userResponseDTO = userMapper.userToUserResponse(findUserById(userId));
        LOGGER.trace("User with userId {} data {}",userId,userResponseDTO);
        return userResponseDTO;
    }

    @Override
    public UserResponseDTO updateUserDetails(UpdateUserDetailsRequestDTO userRequestDTO, String userId) {
        LOGGER.trace("Update user data {} with userId {}",userRequestDTO,userId);
        User user = findUserById(userId);
        userMapper.updateUserFromDTO(userRequestDTO,user);
        return userMapper.userToUserResponse(userRepository.save(user));
    }

    @Override
    public void deleteUserDetails(String userId) {
        LOGGER.trace("Delete user with userId {}",userId);
        findUserById(userId);
        userRepository.deleteById(Integer.valueOf(userId));
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = this.findUserByEmail(email);
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        return org.springframework.security.core.userdetails.User.builder().username(user.getEmail()).password(passwordEncoder.encode(user.getPassword())).
                build();
    }
}
