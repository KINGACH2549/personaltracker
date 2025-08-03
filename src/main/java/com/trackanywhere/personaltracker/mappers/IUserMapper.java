package com.trackanywhere.personaltracker.mappers;

import com.trackanywhere.personaltracker.model.UpdateUserDetailsRequestDTO;
import com.trackanywhere.personaltracker.model.UserRequestDTO;
import com.trackanywhere.personaltracker.model.UserResponseDTO;
import com.trackanywhere.personaltracker.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface IUserMapper {
    User userRequestToUser(UserRequestDTO userRequestDTO);
    UserResponseDTO userToUserResponse(User user);
    void updateUserFromDTO(UpdateUserDetailsRequestDTO userRequestDTO, @MappingTarget User user);
}
