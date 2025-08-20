package dev.kotto.project.RestProject.controller;

import dev.kotto.project.RestProject.dto.UserDTO;
import dev.kotto.project.RestProject.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/rc_users")
public class NewProjectRestController {

    private final UserService userService;

    @GetMapping()
    public List<UserDTO> getAllUsersDTO() {
        return userService.getAllUsersDTO();
    }

    @GetMapping("/{id}")
    public UserDTO getUserDTO(@PathVariable Long id) {
        return userService.getUserDTO(id);
    }

    @PostMapping
    public ResponseEntity<UserDTO> createUserDTO(@Valid @RequestBody UserDTO dto) {
        UserDTO created = userService.createUserDTO(dto);
        return ResponseEntity.ok(created);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserDTO> updateUserDTO(@PathVariable Long id, @Valid @RequestBody UserDTO dto) {
        UserDTO updated = userService.updateUserDTO(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserDTO(@PathVariable Long id) {
        userService.deleteUserDTO(id);
        return ResponseEntity.noContent().build();
    }
}
