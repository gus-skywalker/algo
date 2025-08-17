package com.code.algo.SOLID;

//Princípio: Aberto para extensão, fechado para modificação.
//
//Exemplo: Sistema de cálculo de frete da Amazon.
/*
public class OpenClosedPrinciple {

    // Violação: Novos métodos para cada tipo de frete
    class ShippingCalculator {
        double calculateStandardShipping(Order order) { */
/*...*//*
 }
        double calculatePrimeShipping(Order order) { */
/*...*//*
 } // Precisa modificar a classe
    }

    // Solução:
    interface ShippingMethod {
        double calculate(Order order);
    }

    class StandardShipping implements ShippingMethod { */
/*...*//*
 }
    class PrimeShipping implements ShippingMethod { */
/*...*//*
 }
    class InternationalShipping implements ShippingMethod { */
/*...*//*
 } // Nova classe, sem modificar existentes
}
*/
