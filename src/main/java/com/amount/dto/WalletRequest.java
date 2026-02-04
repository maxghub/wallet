package com.amount.dto;

import java.math.BigDecimal;
import java.util.UUID;

import com.amount.enums.OperationType;
public class WalletRequest {

    public UUID walletId;
    public OperationType operationType;
    public BigDecimal amount;
}


