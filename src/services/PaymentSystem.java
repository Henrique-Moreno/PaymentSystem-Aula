package services;

import interfaces.PaymentProcessor;
import interfaces.PaymentValidator;
import models.Payment;
import models.PaymentResponse;
import java.util.ArrayList;
import java.util.List;

public class PaymentSystem {
    private final List<PaymentProcessor> processors;
    private final List<PaymentValidator> validators;

    public PaymentSystem() {
        this.processors = new ArrayList<>();
        this.validators = new ArrayList<>();

        // Registrar processadores
        processors.add(new CardProcessor());
        processors.add(new PixProcessor());

        // Registrar validadores
        validators.add(new MinimumValueValidator());
    }

    public PaymentResponse executePayment(Payment payment) {
        // Executar validações
        for (PaymentValidator validator : validators) {
            if (!validator.validate(payment)) {
                return new PaymentResponse(
                        false,
                        validator.getErrorMessage(),
                        payment
                );
            }
        }

        // Encontrar e executar processador adequado
        for (PaymentProcessor processor : processors) {
            if (processor.supports(payment.type())) {
                return processor.process(payment);
            }
        }

        return new PaymentResponse(
                false,
                "Payment type not supported",
                payment
        );
    }
}
