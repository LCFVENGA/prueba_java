package com.example.riskassessment.application.service;

import com.example.riskassessment.application.port.out.RiskResult;
import com.example.riskassessment.domain.Category;
import com.example.riskassessment.domain.RiskLevel;
import com.example.riskassessment.domain.Transaction;
import com.example.riskassessment.exception.TransactionValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RiskAssessmentServiceTest {

    private final RiskAssessmentService service = new RiskAssessmentService();
    @Test
    void testAmountsBoundary() {
        assertEquals(RiskLevel.LOW, service.calculateRisk(new Transaction(new BigDecimal("999"), "CO", "CO", LocalDateTime.now(), Category.SHOPPING)).riskLevel);
        assertEquals(RiskLevel.MIDDLE, service.calculateRisk(new Transaction(new BigDecimal("1000"), "CO", "CO", LocalDateTime.now(), Category.SHOPPING)).riskLevel);
        assertEquals(RiskLevel.MIDDLE, service.calculateRisk(new Transaction(new BigDecimal("1001"), "CO", "CO", LocalDateTime.now(), Category.SHOPPING)).riskLevel);
        assertEquals(RiskLevel.MIDDLE, service.calculateRisk(new Transaction(new BigDecimal("9999"), "CO", "CO", LocalDateTime.now(), Category.SHOPPING)).riskLevel);
        assertEquals(RiskLevel.MIDDLE, service.calculateRisk(new Transaction(new BigDecimal("10000"), "CO", "CO", LocalDateTime.now(), Category.SHOPPING)).riskLevel);
    }

    @Test
    void testNightHours() {
        LocalDateTime t1 = LocalDateTime.of(2025,1,1,22,0);
        LocalDateTime t2 = LocalDateTime.of(2025,1,1,23,0);
        LocalDateTime t3 = LocalDateTime.of(2025,1,2,5,59);
        LocalDateTime t4 = LocalDateTime.of(2025,1,2,6,0);
        assertEquals(RiskLevel.MIDDLE, service.calculateRisk(new Transaction(new BigDecimal("100"), "CO", "CO", t1, Category.SHOPPING)).riskLevel);
        assertEquals(RiskLevel.MIDDLE, service.calculateRisk(new Transaction(new BigDecimal("100"), "CO", "CO", t2, Category.SHOPPING)).riskLevel);
        assertEquals(RiskLevel.MIDDLE, service.calculateRisk(new Transaction(new BigDecimal("100"), "CO", "CO", t3, Category.SHOPPING)).riskLevel);
        assertEquals(RiskLevel.LOW, service.calculateRisk(new Transaction(new BigDecimal("100"), "CO", "CO", t4, Category.SHOPPING)).riskLevel);
    }

    @Test
    void testSanctionedCountryAndHighRiskCategoryAndInternational() {
        LocalDateTime now = LocalDateTime.now();
        RiskResult r1 = service.calculateRisk(new Transaction(new BigDecimal("500"), "IRAN", "IRAN", now, Category.SHOPPING));
        assertEquals(RiskLevel.MIDDLE, r1.riskLevel);
        RiskResult r2 = service.calculateRisk(new Transaction(new BigDecimal("500"), "CO", "CO", now, Category.CRYPTO));
        assertEquals(RiskLevel.MIDDLE, r2.riskLevel);
        RiskResult r3 = service.calculateRisk(new Transaction(new BigDecimal("500"), "CO", "US", now, Category.SHOPPING));
        assertEquals(RiskLevel.MIDDLE, r3.riskLevel);
    }

    @Test
    void testInvalids() {
        assertThrows(TransactionValidationException.class, () ->
                service.calculateRisk(new Transaction(new BigDecimal("0"), "CO", "CO", LocalDateTime.now(), Category.SHOPPING)));

        assertThrows(TransactionValidationException.class, () ->
                service.calculateRisk(new Transaction(new BigDecimal("10"), "", "CO", LocalDateTime.now(), Category.SHOPPING)));

        assertThrows(TransactionValidationException.class, () ->
                service.calculateRisk(new Transaction(new BigDecimal("10"), "CO", "CO", LocalDateTime.now().plusDays(1), Category.SHOPPING)));
    }
}
