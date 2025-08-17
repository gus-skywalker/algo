package com.code.algo.SOLID;

//Princípio: Subtipos devem ser substituíveis por seus tipos base.
//
//Exemplo: Sistema de desconto (Prime vs. Não-Prime).
/*
public class LiskovSubstitutionPrinciple {

    // Violação:
    class Discount {
        double apply(double price) {
            return price * 0.9;
        }
    }

    class PrimeDiscount extends Discount {
        @Override
        double apply(double price) {
            if (price < 10) throw new Exception("Desconto não aplicável"); // Quebra LSP
            return super.apply(price);
        }
    }

    // Solução:
    interface Discount {
        double apply(double price);
    }

    class StandardDiscount implements Discount { */
/*...*//*

    }

    class PrimeDiscount implements Discount { */
/*...*//*

    } // Não impõe pré-condições mais rígidas

}*/
