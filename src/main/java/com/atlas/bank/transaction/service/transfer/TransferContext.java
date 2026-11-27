package com.atlas.bank.transaction.service.transfer;

import java.math.BigDecimal;

import com.atlas.bank.account.model.Account;

public record TransferContext(Account from, Account to, BigDecimal amount) {
}
