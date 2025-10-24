package com.exercise.springpractice.user.dto;

import com.exercise.springpractice.user.entity.UserEntity;
import lombok.Getter;
import lombok.Setter;
import org.apache.catalina.User;

@Getter @Setter
public class CreateUserRequestDTO {
    private  String email;
    private  String password;
    private  String nickname;


    public UserEntity toEntity() {
        return UserEntity.builder()
                .email(email)
                .password(password)
                .nickname(nickname)
                .build();
    }
}
