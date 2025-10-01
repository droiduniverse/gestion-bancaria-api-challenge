package com.challenge.crudbanco.repository;

import com.challenge.crudbanco.entity.Bank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankRepository extends JpaRepository<Bank, Long> {

  Optional<Bank> findByCbu(String cbu);

}
