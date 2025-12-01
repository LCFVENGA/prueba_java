package com.example.riskassessment.adapters.inbound;

import com.example.riskassessment.application.port.in.RiskCalculatorUseCase;
import com.example.riskassessment.application.port.out.RiskResult;
import com.example.riskassessment.domain.Category;
import com.example.riskassessment.domain.Transaction;
import com.example.riskassessment.exception.TransactionValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/risk")
public class RiskController {

    private final RiskCalculatorUseCase service;

    public RiskController(RiskCalculatorUseCase service) {
        this.service = service;
    }

    @PostMapping("/calculate")
    public ResponseEntity<ApiResponse<RiskResultDTO>> calculate(@RequestBody TransactionDTO dto) {
        try {
            validate(dto);
            Transaction tx = new Transaction(
                    dto.amount == null ? null : dto.amount,
                    dto.sourceCountry,
                    dto.destinationCountry,
                    dto.timestamp,
                    Category.valueOf(dto.category)
            );
            RiskResult result = service.calculateRisk(tx);
            RiskResultDTO out = new RiskResultDTO();
            out.riskLevel = result.riskLevel;
            out.score = result.score;
            out.appliedRules = result.appliedRules;




            return ResponseEntity.ok(ApiResponseUtil.success("ok",out));
        } catch (TransactionValidationException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    ApiResponseUtil.error(HttpStatus.BAD_REQUEST.value(), ex.getMessage(), null)
            );
        }
        catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    ApiResponseUtil.error(HttpStatus.BAD_REQUEST.value(),
                            "Categoría inválida: " + dto.category, null)
            );
        }
        catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    ApiResponseUtil.error(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage(), null)
            );
        }

    }

    private void validate(TransactionDTO tx) {
        if (tx.getCategory() == null || tx.getCategory().isBlank())
            throw new TransactionValidationException("Categoría inválida");
    }

}
