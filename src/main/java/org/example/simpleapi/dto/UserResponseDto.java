package org.example.simpleapi.dto;

public class UserResponseDto {
  private Long id;
  private String login;

  public UserResponseDto(Long id, String login) {
    this.id = id;
    this.login = login;
  }

  public Long getId() {
    return id;
  }

  public String getLogin() {
    return login;
  }
}
