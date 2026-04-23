package com.mycompany.app;

import java.util.List;
import java.util.ArrayList;

/**
 * Implementation of the Factorizer interface using a singleton pattern.
 */
class FactorizerImpl implements Factorizer {

    private static FactorizerImpl instance;

    private FactorizerImpl() {}

    /**
     * Returns singleton instance.
     */
    public static FactorizerImpl getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    /**
     * Processes input arguments and prints factorization results.
     */
    @Override
    public void run(String[] args) {
        for (String arg : args) {
            try {
                long n = Long.parseLong(arg);

                List<Integer> factors = factorize(n);
                boolean isPrime = (factors.size() == 1);

                System.out.println(" - n=" + n + " -> " + factors +
                        (isPrime ? " (isPrime)" : ""));

            } catch (Exception e) {
                System.out.println(" - n=" + arg + " -> [] (not a number)");
            }
        }
    }

    /**
     * Factorizes a number into prime factors.
     *
     * @param n number to factorize
     * @return list of factors
     */
    @Override
    public List<Integer> factorize(Long n) {

        if (n < 0) {
            throw new IllegalArgumentException("negative argument");
        }

        List<Integer> factors = new ArrayList<>();
        long d = 2;

        while (n > 1) {
            while (n % d == 0) {
                factors.add((int) d);
                n /= d;
            }
            d++;
        }
        return factors;
    }
}