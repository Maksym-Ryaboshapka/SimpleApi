package org.example.simpleapi.service;

import java.util.List;
import java.util.Optional;

import org.example.simpleapi.dto.UserPatchDto;
import org.example.simpleapi.model.User;
import org.example.simpleapi.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
  private final UserRepository repo;

  public UserService(UserRepository repo) {
    this.repo = repo;
  }

  public List<User> getAllUsers() {
    return repo.findAll();
  }

  public User createUser(String login, String password) {
    User user = new User();
    user.setLogin(login);
    user.setPassword(password);

    return repo.save(user);
  }

  public Optional<User> patchUser(Long id, UserPatchDto patch) {
    return repo.findById(id)
            .map(u -> {
              if (patch.getLogin() != null) u.setLogin(patch.getLogin());
              if (patch.getPassword() != null) u.setPassword(patch.getPassword());

              return repo.save(u);
            });
  }

  public boolean deleteUser(Long id) {
    return repo.findById(id)
            .map(u -> {
              repo.delete(u);
              return true;
            })
            .orElse(false);
  }
}
