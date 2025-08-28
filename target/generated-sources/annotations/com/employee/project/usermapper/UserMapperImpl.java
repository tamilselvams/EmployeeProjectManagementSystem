package com.employee.project.usermapper;

import com.employee.project.mapper.UserMapper;
import com.example.user.dto.UserDto;
import com.employee.project.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T11:42:09+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.4 (OpenLogic)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User convertUserEntity(UserDto userDto) {
        if ( userDto == null ) {
            return null;
        }

        User user = new User();

        return user;
    }

    @Override
    public UserDto convertUserDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        return userDto;
    }
}
