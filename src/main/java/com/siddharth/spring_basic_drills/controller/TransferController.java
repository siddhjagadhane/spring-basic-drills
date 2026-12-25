package com.siddharth.spring_basic_drills.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.siddharth.spring_basic_drills.dto.TransferRequest;

@RestController
public class TransferController {
    @PostMapping("/transfers")
    public String createTransfer(@RequestBody TransferRequest request) {
        return "Receive transfer from " + request.fromWalletId() + " amount " + request.amount();
    }
}
