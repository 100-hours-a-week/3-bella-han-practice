package com.exercise.springpractice.user.dto;

import com.exercise.springpractice.user.entity.UserEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {
    private Long userId;
    private String email;
    private String nickname;

    // entity -> dto
    public static UserResponseDTO of(UserEntity user) {
        return new UserResponseDTO(user.getUserId(), user.getEmail(), user.getNickname());
    }

    public UserResponseDTO(Long userId, String email, String nickname) {
        this.userId = userId;
        this.email = email;
        this.nickname = nickname;
    }
}


