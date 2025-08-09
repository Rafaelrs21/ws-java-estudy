package interface_.contractService.interfaces;

public interface OnlyPaymentService {
    double paymentFree(Double amount);
    double interest(double amount, Integer months);
}
