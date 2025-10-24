package com.exercise.springpractice.user.controller;


import com.exercise.springpractice.user.dto.CreateUserRequestDTO;
import com.exercise.springpractice.user.dto.UserResponseDTO;
import com.exercise.springpractice.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
// 클라이언트 요청을 받고, 요청을 서비스에 전달, 결과를 응답으로 반환.
    private final UserService userService;


    @PostMapping("/signup")
    public UserResponseDTO userCreate(@RequestBody CreateUserRequestDTO createUserRequestDTO) {
         UserResponseDTO createUserResponseDTO = userService.create(createUserRequestDTO);
         return createUserResponseDTO;
    }

    @GetMapping("/{id}")
    public UserResponseDTO userMe(@PathVariable Long id) {
        UserResponseDTO userReponseDTO = userService.getUserById(id);
        return userReponseDTO;

    }

}
