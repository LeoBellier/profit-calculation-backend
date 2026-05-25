package xyz.leobellier.profitcalculationbackend.shared.exception;

public class InvalidCalculationDataException extends RuntimeException {
  public InvalidCalculationDataException(String message) {
    super(message);
  }
}
