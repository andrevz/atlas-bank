package com.atlas.bank.transaction.service.factory;

import java.math.BigDecimal;

import com.atlas.bank.transaction.model.Transaction;
import com.atlas.bank.transaction.service.transfer.TransferContext;

public class TransactionFactory {
    public static Transaction createTransaction(TransferContext ctx, BigDecimal fee) {
        Transaction transaction = new Transaction();
        transaction.setType("TRANSFER");
        transaction.setSourceAccountId(ctx.from().getId());
        transaction.setTargetAccountId(ctx.to().getId());
        transaction.setAmount(ctx.amount());
        transaction.setFee(fee);
        transaction.setStatus("EXECUTED");

        return transaction;
    }
}
