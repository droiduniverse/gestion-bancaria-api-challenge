package com.challenge.crudbanco.controller;

import com.challenge.crudbanco.auth.*;
import com.challenge.crudbanco.config.ApplicationConfig;
import com.challenge.crudbanco.config.SecurityConfig;
import com.challenge.crudbanco.auth.JwtService;
import com.challenge.crudbanco.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@Import({SecurityConfig.class, ApplicationConfig.class}) // <-- SE AGREGA ApplicationConfig
public class AuthControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private AuthService authService;

  @MockBean
  private JwtService jwtService;

  @MockBean
  private UserRepository userRepository;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  void whenLoginWithValidCredentials_shouldReturnToken() throws Exception {
    LoginRequest loginRequest = new LoginRequest("user", "password");
    AuthResponse authResponse = new AuthResponse("mock-jwt-token");


    given(authService.login(any(LoginRequest.class))).willReturn(authResponse);

    mockMvc.perform(post("/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(loginRequest))
        .with(csrf()))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.token").value("mock-jwt-token"));
  }

  @Test
  void whenRegisterNewUser_shouldReturnToken() throws Exception {
    RegisterRequest registerRequest = new RegisterRequest("newUser", "newPassword");
    AuthResponse authResponse = new AuthResponse("mock-jwt-token-for-new-user");

    given(authService.register(any(RegisterRequest.class))).willReturn(authResponse);

    mockMvc.perform(post("/auth/register")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(registerRequest))
        .with(csrf()))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.token").value("mock-jwt-token-for-new-user"));
  }
}

