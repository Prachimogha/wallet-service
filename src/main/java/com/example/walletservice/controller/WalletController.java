package com.example.walletservice.controller;

import com.example.walletservice.entity.Wallet;
import com.example.walletservice.service.WalletService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public Wallet createWallet(@RequestBody Wallet wallet) {
        return walletService.createWallet(wallet);
    }

    @GetMapping
    public List<Wallet> getAllWallets() {
        return walletService.getAllWallets();
    }

    @GetMapping("/{id}")
    public Wallet getWalletById(@PathVariable UUID id) {
        return walletService.getWalletById(id);
    }

    @PutMapping("/{id}/deposit")
    public Wallet deposit(@PathVariable UUID id,
                          @RequestParam BigDecimal amount) {
        return walletService.deposit(id, amount);
    }

    @PutMapping("/{id}/withdraw")
    public Wallet withdraw(@PathVariable UUID id,
                           @RequestParam BigDecimal amount) {
        return walletService.withdraw(id, amount);
    }
}
