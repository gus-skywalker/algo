package com.code.algo.Algorithms.basic;

import java.util.*;

public class StringDecoder {
    public static String decodeString(String s) {
        Stack<Integer> counts = new Stack<>();
        Stack<StringBuilder> resultStack = new Stack<>();
        StringBuilder current = new StringBuilder();
        int k = 0;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                // construir o número (caso seja mais de um dígito)
                k = k * 10 + (ch - '0');
            } else if (ch == '[') {
                // empilha o número e a string atual
                counts.push(k);
                resultStack.push(current);
                // reinicia para a nova string interna
                current = new StringBuilder();
                k = 0;
            } else if (ch == ']') {
                // desempilha e repete a string atual
                StringBuilder decoded = resultStack.pop();
                int repeatTimes = counts.pop();
                for (int i = 0; i < repeatTimes; i++) {
                    decoded.append(current);
                }
                current = decoded;
            } else {
                // caractere alfabético comum
                current.append(ch);
            }
        }

        return current.toString();
    }

    public static String decodeStringRecursive(String s) {
        return decode(s, new int[]{0});
    }

    private static String decode(String s, int[] index) {
        StringBuilder result = new StringBuilder();
        int k = 0;

        while (index[0] < s.length()) {
            char ch = s.charAt(index[0]);

            if (Character.isDigit(ch)) {
                k = k * 10 + (ch - '0');
                index[0]++;
            } else if (ch == '[') {
                index[0]++; // pula o '['
                String decoded = decode(s, index); // chamada recursiva
                for (int i = 0; i < k; i++) {
                    result.append(decoded);
                }
                k = 0; // reseta o multiplicador
            } else if (ch == ']') {
                index[0]++; // pula o ']'
                return result.toString(); // encerra esta chamada recursiva
            } else {
                result.append(ch);
                index[0]++;
            }
        }

        return result.toString();
    }


    public static void main(String[] args) {
        System.out.println(decodeStringRecursive("2[a]3[bc]"));       // aabcbcbc
        System.out.println(decodeStringRecursive("3[a2[c]]"));        // accaccacc
        System.out.println(decodeStringRecursive("2[abc]3[cd]ef"));   // abcabccdcdcdef
    }
}
