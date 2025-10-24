package com.exercise.springpractice.user.entity;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter @Setter
@AllArgsConstructor
@Builder
@Table(name = "users") // 실제 DB 테이블 이름과 매핑
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto_increment
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "email", length = 30, nullable = false, unique = true)
    private String email;

    @Column(name = "nickname", length = 20, nullable = false, unique = true)
    private String nickname;

    @Column(name = "password", length = 255, nullable = false)
    private String password;

    @Column(name = "user_profile_url", length = 255)
    private String userProfileUrl;

    // tinyint(1) -> boolean 으로 매핑 가능
    @Column(name = "is_deleted")
    private Boolean isDeleted = false;


    public UserEntity(Long userId, String email, String nickname, String password) {
        this.userId = userId;
        this.email = email;
        this.nickname = nickname;
        this.password = password;
    }


    public UserEntity() {

    }
}
