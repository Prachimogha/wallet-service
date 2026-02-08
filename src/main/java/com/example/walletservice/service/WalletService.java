package com.example.walletservice.service;

import com.example.walletservice.entity.Wallet;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface WalletService {

    Wallet createWallet(Wallet wallet);

    List<Wallet> getAllWallets();

    Wallet getWalletById(UUID id);

    Wallet deposit(UUID id, BigDecimal amount);

    Wallet withdraw(UUID id, BigDecimal amount);
}

