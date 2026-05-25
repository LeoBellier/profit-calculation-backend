package xyz.leobellier.profitcalculationbackend.profit.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationRequest;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationResponse;
import xyz.leobellier.profitcalculationbackend.profit.service.ProfitCalculationService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/profit-calculations")
public class ProfitCalculationController {
    private final ProfitCalculationService service;

    public ProfitCalculationController(ProfitCalculationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProfitCalculationResponse> calculate(@Valid @RequestBody ProfitCalculationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.calculate(request));
    }

}
