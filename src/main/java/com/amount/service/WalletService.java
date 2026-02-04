package com.amount.service;


import com.amount.dto.WalletRequest;
import com.amount.entity.Wallet;
import com.amount.enums.OperationType;
import com.amount.repo.WalletRepository;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class WalletService {

    private final WalletRepository repository;

    public WalletService(WalletRepository repository) {
        this.repository = repository;
    }

    public String processWallet(WalletRequest request) {

        Wallet wallet = repository.findById(request.walletId)
                .orElse(new Wallet(request.walletId)); // default 1000

        // DEPOSIT
        if (request.operationType == OperationType.DEPOSIT) {
            wallet.setBalance(wallet.getBalance().add(request.amount));
            repository.save(wallet);

            return "Deposit successful. Current balance: " + wallet.getBalance();
        }

        // WITHDRAW
        if (request.operationType == OperationType.WITHDRAW) {

            if (request.amount.compareTo(wallet.getBalance()) > 0) {
                return "Error: Insufficient balance. Current balance: " + wallet.getBalance();
            }

            wallet.setBalance(wallet.getBalance().subtract(request.amount));
            repository.save(wallet);

            return "Withdraw successful. Remaining balance: " + wallet.getBalance();
        }

        return "Invalid operation";
    }

    public BigDecimal getBalance(UUID walletId) {
        Wallet wallet = repository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        return wallet.getBalance();
    }
}

