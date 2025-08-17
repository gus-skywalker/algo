package com.code.algo.SOLID;

//Princípio: Muitas interfaces específicas são melhores que uma geral.
//
//Exemplo: Sistema de permissões de usuário.
/*
public class InterfaceSegregationPrinciple {

    // Violação: Interface "gordura"
    interface UserActions {
        void placeOrder();
        void cancelOrder();
        void manageInventory(); // Não relevante para clientes comuns
    }

    // Solução:
    interface CustomerActions {
        void placeOrder();
        void cancelOrder();
    }

    interface AdminActions {
        void manageInventory();
    }

    class Customer implements CustomerActions { */
/*...*//*
 }
    class Admin implements CustomerActions, AdminActions { */
/*...*//*
 }
}
*/
