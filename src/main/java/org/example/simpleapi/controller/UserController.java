package org.example.simpleapi.controller;

import java.util.List;

import org.example.simpleapi.dto.UserCreateDto;
import org.example.simpleapi.dto.UserPatchDto;
import org.example.simpleapi.dto.UserResponseDto;
import org.example.simpleapi.model.User;
import org.example.simpleapi.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
  private final UserService service;

  public UserController(UserService service) {
    this.service = service;
  }

  @GetMapping
  public List<UserResponseDto> getAllUsers() {
    return service.getAllUsers().stream()
            .map(u -> new UserResponseDto(u.getId(), u.getLogin()))
            .toList();
  }

  @PostMapping
  public UserResponseDto createUser(@RequestBody UserCreateDto dto) {
    User user = service.createUser(dto.getLogin(), dto.getPassword());
    return new UserResponseDto(user.getId(), user.getLogin());
  }

  @PatchMapping("/{id}")
  public ResponseEntity<User> patchUser(@PathVariable Long id, @RequestBody UserPatchDto patch) {
    return service.patchUser(id, patch)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
    boolean deleted = service.deleteUser(id);
    return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
