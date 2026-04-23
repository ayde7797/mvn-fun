package com.mycompany.app;

import java.util.List;

/**
 * Interface for a component that factorizes numbers into prime factors.
 */
public interface Factorizer {

    /**
     * Runs the factorizer for given arguments.
     *
     * @param args input numbers as strings
     */
    void run(String[] args);

    /**
     * Factorizes a number into its prime factors.
     *
     * @param n number to factorize
     * @return list of prime factors
     */
    List<Integer> factorize(Long n);

    /**
     * Returns the singleton instance of the factorizer.
     *
     * @return Factorizer instance
     */
    static Factorizer getInstance() {
        return FactorizerImpl.getInstance();
    }
}