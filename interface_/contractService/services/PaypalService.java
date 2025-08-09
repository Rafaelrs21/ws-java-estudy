package interface_.contractService.services;

import interface_.contractService.interfaces.OnlyPaymentService;

public class PaypalService implements OnlyPaymentService {
    @Override
    public double paymentFree(Double amount) {
        return amount * 0.02;
    }

    @Override
    public double interest(double amount, Integer months) {
        return amount * 0.01 * months;
    }
}
