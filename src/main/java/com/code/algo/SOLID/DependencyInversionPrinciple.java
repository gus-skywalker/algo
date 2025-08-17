package com.code.algo.SOLID;

//Princípio: Dependa de abstrações, não de implementações.
//"Abstrações não devem depender de detalhes. Detalhes devem depender de abstrações."
//
//Exemplo: Sistema de pagamentos da Amazon.
/*
public class DependencyInversionPrinciple {

    // Violação: Dependência direta
    class PaymentProcessor {
        private CreditCardPayment payment = new CreditCardPayment(); // Acoplamento forte
    }

    // Solução:
    interface PaymentMethod {
        void pay(double amount);
    }

    class PaymentProcessor {
        private final PaymentMethod payment;

        public PaymentProcessor(PaymentMethod payment) { // Injeção de dependência
            this.payment = payment;
        }
    }

    // Implementações:
    class CreditCardPayment implements PaymentMethod { */
/*...*//*
 }
    class PixPayment implements PaymentMethod { */
/*...*//*
 }
    class CryptoPayment implements PaymentMethod { */
/*...*//*
 }
}
*/
