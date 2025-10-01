package com.challenge.crudbanco.service;

import com.challenge.crudbanco.entity.Bank;
import com.challenge.crudbanco.repository.BankRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BankService {

  @Autowired
  private BankRepository bankRepository;

  public List<Bank> findAllBanks() {
    return bankRepository.findAll();
  }

  public Optional<Bank> findBankById(Long id) {
    return bankRepository.findById(id);
  }

  public Bank saveBank(Bank bank) {
    Optional<Bank> existingBank = bankRepository.findByCbu(bank.getCbu());
    if (existingBank.isPresent()) {
      throw new IllegalStateException("Ya existe un banco con el CBU " + bank.getCbu());
    }
    return bankRepository.save(bank);
  }

  public Bank updateBank(Long id, Bank bankDetails) {
    Bank bank = bankRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Bank not found for this id :: " + id));

    bank.setName(bankDetails.getName());
    bank.setCbu(bankDetails.getCbu());

    return bankRepository.save(bank);
  }

  public void deleteBank(Long id) {
    Bank bank = bankRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Bank not found for this id :: " + id));
    bankRepository.delete(bank);
  }
}
