package com.siddharth.spring_basic_drills.service;

import com.siddharth.spring_basic_drills.dto.TransferRequest;
import org.springframework.stereotype.Service;

@Service
public class TransferService {
    public String processTransfer(TransferRequest request) {
        if (request.fromWalletId() == null) {
            return " Rejected: fromWalletId is required ";
        }
        if (request.amount() == null || request.amount() <= 0) {
            return " Rejected: amount must be greater than zero ";
        }
        return " Approved transfer from " + request.fromWalletId() + " amount " + request.amount();
    }
}
