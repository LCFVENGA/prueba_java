package com.example.riskassessment.application.port.in;

import com.example.riskassessment.application.port.out.RiskResult;
import com.example.riskassessment.domain.Transaction;

public interface RiskCalculatorUseCase {
    RiskResult calculateRisk(Transaction transaction);
}
