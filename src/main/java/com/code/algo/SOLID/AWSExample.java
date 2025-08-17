package com.code.algo.SOLID;


//Carrinho de Compras (SOLID)
//1. Microserviços: Cada serviço (ex.: Catálogo, Carrinho, Pagamento) segue SRP.
//
//2. Plugins AWS: Novos recursos (ex.: tipos de banco de dados no RDS) seguem OCP.
//
//3. Polimorfismo em DynamoDB: Consultas usam LSP para diferentes tipos de dados.
//
//4. APIs Granulares: AWS SDK segue ISP (ex.: S3Client vs. EC2Client).
//
//5 . Inversão de Dependência: Classes recebem abstrações de clients (ex.: EventPublisher) via construtor,
//    permitindo substituir SQS/SNS sem modificar o código.
/*
public class IntegratedExample {

    // 1. SRP
    class Cart {
        private List<Item> items;
        void addItem(Item item) { */
/*...*//*
 } // Única responsabilidade: gerenciar itens
    }

    // 2. OCP
    interface PricingStrategy {
        double calculatePrice(Item item);
    }
    class StandardPricing implements PricingStrategy { */
/*...*//*
 }
    class PrimeDayPricing implements PricingStrategy { */
/*...*//*
 }

    // 3. LSP
    class Discount {
        double apply(Item item) { return item.basePrice(); } // Default: sem desconto
    }
    class PrimeDiscount extends Discount { */
/*...*//*
 } // Substituível

    // 4. ISP
    interface CartActions {
        void checkout();
    }
    interface WishlistActions {
        void saveForLater();
    }

    // 5. DIP
    class CheckoutService {
        private final PaymentMethod payment;
        public CheckoutService(PaymentMethod payment) { */
/*...*//*
 }
    }
}
*/
