package com.example.riskassessment.application.service;

import com.example.riskassessment.application.port.in.RiskCalculatorUseCase;
import com.example.riskassessment.application.port.out.RiskResult;
import com.example.riskassessment.domain.Category;
import com.example.riskassessment.domain.RiskLevel;
import com.example.riskassessment.domain.Transaction;
import com.example.riskassessment.exception.TransactionValidationException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class RiskAssessmentService implements RiskCalculatorUseCase {

    private static final java.util.Set<String> SANCTIONED = java.util.Set.of("IRAN", "NORTH_KOREA", "CHINA");

    @Override
    public RiskResult calculateRisk(Transaction transaction) {
        validate(transaction);

        List<String> applied = new ArrayList<>();
        RiskLevel base = baseRisk(transaction.getAmount());
        RiskLevel finalRisk = applyIncrements(base, transaction, applied);
        int score = computeScore(finalRisk);

        return new RiskResult(finalRisk, score, applied);
    }

    private void validate(Transaction tx) {
        if (tx == null) throw new TransactionValidationException("Transaction is null");
        if (tx.getAmount() == null || tx.getAmount().compareTo(BigDecimal.ZERO) <= 0)
            throw new TransactionValidationException("Monto inválido: debe ser mayor a 0");
        if (tx.getSourceCountry() == null || tx.getSourceCountry().isBlank())
            throw new TransactionValidationException("País de origen vacío");
        if (tx.getDestinationCountry() == null || tx.getDestinationCountry().isBlank())
            throw new TransactionValidationException("País de destino vacío");
        if (tx.getTimestamp() == null || tx.getTimestamp().isAfter(LocalDateTime.now()))
            throw new TransactionValidationException("Fecha de transacción inválida");
    }
    private RiskLevel baseRisk(BigDecimal amount) {
        if (amount.compareTo(new BigDecimal("10000")) > 0) return RiskLevel.HIGH;
        if (amount.compareTo(new BigDecimal("1000")) >= 0) return RiskLevel.MIDDLE;
        return RiskLevel.LOW;
    }

    private RiskLevel applyIncrements(RiskLevel base, Transaction tx, List<String> applied) {
        RiskLevel current = base;

        int hour = tx.getTimestamp().getHour();
        boolean isNight = (hour >= 22 || hour < 6);
        if (isNight && current != RiskLevel.HIGH) {
            current = increment(current);
            applied.add("Horario nocturno");
        }

        if (SANCTIONED.contains(tx.getSourceCountry().toUpperCase()) && current != RiskLevel.HIGH) {
            current = increment(current);
            applied.add("País sancionado");
        }

        if ((tx.getCategory() == Category.CRYPTO ||
                tx.getCategory() == Category.GAMBLING ||
                tx.getCategory() == Category.BLACK_MARKET) && current != RiskLevel.HIGH) {
            current = increment(current);
            applied.add("Categoría de alto riesgo");
        }

        if (!tx.getSourceCountry().equalsIgnoreCase(tx.getDestinationCountry()) && current != RiskLevel.HIGH) {
            current = increment(current);
            applied.add("Transacción internacional");
        }

        return current;
    }

    private RiskLevel increment(RiskLevel rl) {
        return switch (rl) {
            case LOW -> RiskLevel.MIDDLE;
            case MIDDLE -> RiskLevel.HIGH;
            default -> rl;
        };
    }

    private int computeScore(RiskLevel level) {
        return switch (level) {
            case LOW -> 20;
            case MIDDLE -> 55;
            case HIGH -> 85;
        };
    }
}
