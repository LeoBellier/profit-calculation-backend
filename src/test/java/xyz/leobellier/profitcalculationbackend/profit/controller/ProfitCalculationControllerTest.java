package xyz.leobellier.profitcalculationbackend.profit.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationRequest;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationResponse;
import xyz.leobellier.profitcalculationbackend.profit.entity.ProfitResultType;
import xyz.leobellier.profitcalculationbackend.profit.service.ProfitCalculationService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProfitCalculationController.class)
class ProfitCalculationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ProfitCalculationService service;

    @Test
    void shouldReturnCreatedWhenCalculationIsSuccessful() throws Exception {
        ProfitCalculationRequest request = new ProfitCalculationRequest(
                "SHP-001",
                new BigDecimal("230.50"),
                new BigDecimal("200.00"),
                BigDecimal.ZERO
        );

        ProfitCalculationResponse response = new ProfitCalculationResponse(
                1L,
                "SHP-001",
                "Acme Corporation",
                new BigDecimal("230.50"),
                new BigDecimal("200.00"),
                new BigDecimal("30.50"),
                ProfitResultType.PROFIT,
                "EUR",
                LocalDateTime.of(2026, 5, 25, 10, 30)
        );

        Mockito.when(service.calculate(any(ProfitCalculationRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/profit-calculations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.calculationId").value(1))
                .andExpect(jsonPath("$.trackingNumber").value("SHP-001"))
                .andExpect(jsonPath("$.customer").value("Acme Corporation"))
                .andExpect(jsonPath("$.totalIncome").value(230.50))
                .andExpect(jsonPath("$.totalCost").value(200.00))
                .andExpect(jsonPath("$.profitOrLoss").value(30.50))
                .andExpect(jsonPath("$.resultType").value("PROFIT"))
                .andExpect(jsonPath("$.currency").value("EUR"));
    }

    @Test
    void shouldReturnBadRequestWhenTrackingNumberIsBlank() throws Exception {
        String requestBody = """
                {
                  "trackingNumber": "",
                  "income": 230.5,
                  "cost": 200,
                  "additionalCost": 0
                }
                """;

        mockMvc.perform(post("/api/profit-calculations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());

        Mockito.verifyNoInteractions(service);
    }

    @Test
    void shouldReturnBadRequestWhenIncomeIsMissing() throws Exception {
        String requestBody = """
                {
                  "trackingNumber": "SHP-001",
                  "cost": 200,
                  "additionalCost": 0
                }
                """;

        mockMvc.perform(post("/api/profit-calculations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());

        Mockito.verifyNoInteractions(service);
    }
}