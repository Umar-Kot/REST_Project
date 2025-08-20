package dev.kotto.project.RestProject.service;

import dev.kotto.project.RestProject.dto.UserDTO;
import dev.kotto.project.RestProject.model.User;
import dev.kotto.project.RestProject.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
@Transactional
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

//    DTO

    @Override
    public List<UserDTO> getAllUsersDTO() {
        return userRepository.findAll()
                .stream()
                .map(UserDTO::new)
                .toList();
    }

    @Override
    public UserDTO getUserDTO(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User with id: " + id + " wasn't found"));
        return toDTO(user);
    }

    @Override
    public UserDTO createUserDTO(UserDTO dto) {
        User user = fromDTO(dto);
        userRepository.save(user);
        return toDTO(user);
    }

    @Override
    public UserDTO updateUserDTO(Long id, UserDTO dto) {
        userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User with id " + id + " wasn't found"));
        User user = fromDTO(dto);
        user.setId(id);
        return toDTO(userRepository.save(user));
    }

    @Override
    public void deleteUserDTO(Long id) {
        userRepository.deleteById(id);
    }
    private UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setAge(user.getAge());
        dto.setPassword(null);
        return dto;
    }
    private User fromDTO(UserDTO dto) {
        return User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .age(dto.getAge())
                .password(dto.getPassword())
                .build();
    }
}