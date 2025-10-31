package com.isis.tp;

/**
 * Classe Calculator - Exemple pour le TP de Génie Logiciel
 * Cette classe fournit des opérations mathématiques de base
 */
public class Calculator {

    /**
     * Additionne deux nombres
     * @param a premier nombre
     * @param b deuxième nombre
     * @return la somme de a et b
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Soustrait deux nombres
     * @param a premier nombre
     * @param b deuxième nombre
     * @return la différence de a et b
     */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplie deux nombres
     * @param a premier nombre
     * @param b deuxième nombre
     * @return le produit de a et b
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divise deux nombres
     * @param a premier nombre (dividende)
     * @param b deuxième nombre (diviseur)
     * @return le quotient de a divisé par b
     * @throws ArithmeticException si b est égal à zéro
     */
    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division par zéro impossible");
        }
        return (double) a / b;
    }
}
