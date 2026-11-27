package com.atlas.bank.transaction.service.listener;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.atlas.bank.transaction.service.event.TransactionExecutedEvent;

import lombok.extern.slf4j.Slf4j;

@Component 
@Slf4j 
public class AuditListener {

    @EventListener 
    public void onTransactionExecuted(TransactionExecutedEvent event) {
        log.info("Audit: Transaction executed - ID: {}, Type: {}, Amount: {}", 
            event.transactionId(), event.type(), event.amount());
    }
}
