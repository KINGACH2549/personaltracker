package com.trackanywhere.personaltracker.services;

import com.trackanywhere.personaltracker.model.UpdateUserDetailsRequestDTO;
import com.trackanywhere.personaltracker.model.UserRequestDTO;
import com.trackanywhere.personaltracker.model.UserResponseDTO;
import com.trackanywhere.personaltracker.models.User;

public interface IUserService {

     UserResponseDTO createUser(UserRequestDTO user);

     UserResponseDTO getUserDetails(String userId);

     UserResponseDTO updateUserDetails(UpdateUserDetailsRequestDTO userRequestDTO, String userId);

     void deleteUserDetails(String userId);


}
