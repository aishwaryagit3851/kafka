package com.bankapp.kafka.controller;

import com.bankapp.kafka.dto.TransferRequestDto;
import com.bankapp.kafka.event.TransferCompletedEvent;
import com.bankapp.kafka.service.TransferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfers")
    public ResponseEntity<TransferCompletedEvent> transfer(
            @RequestBody TransferRequestDto request) {

        TransferCompletedEvent event =
                transferService.transfer(request);

        return ResponseEntity.ok(event);
    }
}