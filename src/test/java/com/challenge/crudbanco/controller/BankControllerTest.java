package com.challenge.crudbanco.controller;

import com.challenge.crudbanco.config.ApplicationConfig;
import com.challenge.crudbanco.config.SecurityConfig;
import com.challenge.crudbanco.auth.JwtService;
import com.challenge.crudbanco.service.BankService;
import com.challenge.crudbanco.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BankController.class)
@Import({SecurityConfig.class, ApplicationConfig.class})
public class BankControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private BankService bankService;

  @MockBean
  private JwtService jwtService;

  @MockBean
  private UserRepository userRepository;

  @Test
  void whenAccessProtectedEndpointWithoutAuth_shouldReturnUnauthorized() throws Exception {

    mockMvc.perform(get("/api/v1/banks")
        .with(csrf()))
      .andExpect(status().isForbidden());
  }

  @Test
  @WithMockUser // Simula un usuario ya autenticado
  void whenAccessProtectedEndpointWithAuth_shouldReturnOk() throws Exception {
    mockMvc.perform(get("/api/v1/banks"))
      .andExpect(status().isOk());
  }
}

