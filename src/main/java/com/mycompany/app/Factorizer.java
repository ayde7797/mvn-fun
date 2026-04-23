package com.mycompany.app;

import java.util.List;


public interface Factorizer {

    void run(String[] args);

    List<Integer> factorize(Long n);

    static Factorizer getInstance() {
        return FactorizerImpl.getInstance();
    }
}