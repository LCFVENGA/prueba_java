package com.example.riskassessment.adapters.inbound;

import com.example.riskassessment.domain.RiskLevel;

import java.util.List;

public class RiskResultDTO {
    public RiskLevel riskLevel;
    public int score;
    public List<String> appliedRules;
}
