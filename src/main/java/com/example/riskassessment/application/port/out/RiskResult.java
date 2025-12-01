package com.example.riskassessment.application.port.out;

import com.example.riskassessment.domain.RiskLevel;

import java.util.List;

public class RiskResult {
    public final RiskLevel riskLevel;
    public final int score;
    public final List<String> appliedRules;

    public RiskResult(RiskLevel riskLevel, int score, List<String> appliedRules) {
        this.riskLevel = riskLevel;
        this.score = score;
        this.appliedRules = appliedRules;
    }
}
