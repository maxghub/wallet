package com.amount.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;
@Entity
@Table(name = "wallet")
public class Wallet {

    @Id
    @Column(name = "wallet_id")
    private UUID walletId;

    private BigDecimal balance;

    public Wallet() {}

    // DEFAULT BALANCE = 1000
    public Wallet(UUID walletId) {
        this.walletId = walletId;
        this.balance = BigDecimal.valueOf(1000);
    }

    public UUID getWalletId() {
        return walletId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
