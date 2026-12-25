package com.siddharth.spring_basic_drills.controller;

import com.siddharth.spring_basic_drills.service.TransferService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.siddharth.spring_basic_drills.dto.TransferRequest;

@RestController
public class TransferController {
    public final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfers")
    public String createTransfer(@RequestBody TransferRequest request) {
        return transferService.processTransfer(request);
    }
}
