package interface_.contractService.services;

import interface_.contractService.entities.Contract;
import interface_.contractService.entities.Installment;
import interface_.contractService.interfaces.OnlyPaymentService;

import java.time.LocalDate;

public class ContractService {
     private OnlyPaymentService onlyPaymentService;

    public ContractService(OnlyPaymentService onlyPaymentService) {
        this.onlyPaymentService = onlyPaymentService;
    }

    public void processContract(Contract contract, Integer months){
        double basicQuota = contract.getTotalValue() / months;
        for (int i = 1; i <= months; i++){
            LocalDate dueDate = contract.getDate().plusMonths(i);

            double interest = onlyPaymentService.interest(basicQuota, i);
            double fee = onlyPaymentService.paymentFree(basicQuota + interest);
            double quota = basicQuota + interest + fee;

            contract.getInstallments().add(new Installment(dueDate, quota));
        }
     }
}
