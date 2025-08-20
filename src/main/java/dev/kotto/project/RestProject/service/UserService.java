package dev.kotto.project.RestProject.service;

import dev.kotto.project.RestProject.dto.UserDTO;

import java.util.List;

public interface UserService {

    List<UserDTO> getAllUsersDTO();

    UserDTO getUserDTO(Long id);

    UserDTO createUserDTO(UserDTO dto);

    UserDTO updateUserDTO(Long id, UserDTO dto);

    void deleteUserDTO(Long id);
}
