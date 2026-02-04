package com.amount.controller;

import com.amount.dto.WalletRequest;
import com.amount.service.WalletService;

import java.util.UUID;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService service;

    public WalletController(WalletService service) {
        this.service = service;
    }

    // POST api/v1/wallet
    @PostMapping("/wallet")
    public String walletOperation(@RequestBody WalletRequest request) {
        return service.processWallet(request);
    }

    // GET api/v1/wallets/{WALLET_UUID}
    @GetMapping("/wallets/{walletId}")
    public String getBalance(@PathVariable UUID walletId) {
        return "Current balance: " + service.getBalance(walletId);
    }
}
