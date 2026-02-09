package kz.bank.dto;

import java.math.BigDecimal;

public class TransferRequest {
    public String fromIban;
    public String toIban;
    public BigDecimal amount;
}

