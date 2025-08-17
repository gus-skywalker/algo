package com.code.algo.SOLID;

//Princípio: Uma classe deve ter apenas um motivo para mudar.
//"A classe deve ter apenas uma única responsabilidade" (um único propósito ou função no sistema).
//Se a classe precisar ser alterada, deve ser apenas por um único motivo
//(ex.: mudança nas regras de negócio, mudança na forma de persistência, mudança na forma de exibição, etc.).
//
//Exemplo: Sistema de avaliação de produtos Amazon.
/*
public class SingleResponsibilityPrinciple {

    // Violação: A classe faz muitas coisas
    class ProductReview {
        void addReview(Review review) { */
/*...*//*
 }
        void calculateAverageRating() { */
/*...*//*
 }
        void sendReviewNotification() { */
/*...*//*
 } // Responsabilidade de notificação
    }

    // Solução:
    class ProductReviewService {
        void addReview(Review review) { */
/*...*//*
 }
        void calculateAverageRating() { */
/*...*//*
 }
    }

    class NotificationService {
        void sendReviewNotification(Review review) { */
/*...*//*
 }
    }
}
*/
