package com.exercise.springpractice.user.service;

import com.exercise.springpractice.user.dto.CreateUserRequestDTO;
import com.exercise.springpractice.user.dto.UserResponseDTO;
import com.exercise.springpractice.user.entity.UserEntity;
import com.exercise.springpractice.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    // 핵심 비지니스 로직을 담당, 엔티티와 레포지토리를 조합해서 실제 서비스가 해야 할 일 구현

    // 회원 생성
    public UserResponseDTO create(CreateUserRequestDTO createUserRequestDTO) {
        UserEntity userEntity = createUserRequestDTO.toEntity();
        userRepository.save(userEntity);
        return UserResponseDTO.of(userEntity);
    }
    // 회원 조회
    public UserResponseDTO getUserById(Long Id) {
        UserEntity userEntity = userRepository.findByUserId(Id)
                .orElseThrow(() -> new RuntimeException(("존재하지 않는 이메일입니다.")));
        return UserResponseDTO.of(userEntity);
    }
}
