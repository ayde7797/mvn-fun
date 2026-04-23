package com.mycompany.app;

import java.util.List;
import java.util.ArrayList;

class FactorizerImpl implements Factorizer {

    private static FactorizerImpl instance;

    private FactorizerImpl() {}

    public static FactorizerImpl getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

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

    @Override
    public List<Integer> factorize(Long n) {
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