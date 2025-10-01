package com.challenge.crudbanco.controller;

import com.challenge.crudbanco.entity.Bank;
import com.challenge.crudbanco.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/banks")
public class BankController {

  @Autowired
  private BankService bankService;

  @Autowired
  private RestTemplate restTemplate;

  @GetMapping
  public List<Bank> getAllBanks() {
    return bankService.findAllBanks();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Bank> getBankById(@PathVariable(value = "id") Long bankId) {
    return bankService.findBankById(bankId)
      .map(ResponseEntity::ok)
      .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public Bank createBank(@RequestBody Bank bank) {
    return bankService.saveBank(bank);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Bank> updateBank(@PathVariable(value = "id") Long bankId,
                                         @RequestBody Bank bankDetails) {
    Bank updatedBank = bankService.updateBank(bankId, bankDetails);
    return ResponseEntity.ok(updatedBank);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteBank(@PathVariable(value = "id") Long bankId) {
    bankService.deleteBank(bankId);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/call-all-banks")
  public ResponseEntity<List<Bank>> callAllBanksEndpoint() {
    String url = "http://localhost:8080/api/v1/banks";
    Bank[] banks = restTemplate.getForObject(url, Bank[].class);
    if (banks == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(Arrays.asList(banks));
  }
}
