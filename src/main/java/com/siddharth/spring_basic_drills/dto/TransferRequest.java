package com.siddharth.spring_basic_drills.dto;

public record TransferRequest(
        Long fromWalletId,
        Long amount
){}
