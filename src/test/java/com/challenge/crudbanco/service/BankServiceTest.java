package com.challenge.crudbanco.service;

import com.challenge.crudbanco.entity.Bank;
import com.challenge.crudbanco.repository.BankRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BankServiceTest {

  @Mock
  private BankRepository bankRepository;

  @InjectMocks
  private BankService bankService;

  @Test
  void whenSaveNewBank_thenSuccess() {
    Bank bank = new Bank();
    bank.setName("Banco de la Plaza");
    bank.setCbu("0170042740000005558899");

    when(bankRepository.findByCbu(bank.getCbu())).thenReturn(Optional.empty());
    when(bankRepository.save(any(Bank.class))).thenReturn(bank);

    Bank created = bankService.saveBank(bank);

    assertNotNull(created);
    assertEquals("0170042740000005558899", created.getCbu());
  }

  @Test
  void whenSaveBankWithExistingCbu_thenThrowException() {
    Bank existingBank = new Bank();
    existingBank.setName("Banco Existente");
    existingBank.setCbu("0170042740000005558899");

    when(bankRepository.findByCbu(existingBank.getCbu())).thenReturn(Optional.of(existingBank));

    Exception exception = assertThrows(IllegalStateException.class, () -> {
      bankService.saveBank(existingBank);
    });

    String expectedMessage = "Ya existe un banco con el CBU 0170042740000005558899";
    String actualMessage = exception.getMessage();

    assertTrue(actualMessage.contains(expectedMessage));
  }
}
