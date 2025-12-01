package com.example.riskassessment.adapters.inbound;

import com.example.riskassessment.domain.Category;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class TransactionDTO {
    public BigDecimal amount;
    public String sourceCountry;
    public String destinationCountry;
    public LocalDateTime timestamp;
    public String category;
}
