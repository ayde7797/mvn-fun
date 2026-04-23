package com.mycompany.app;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import static org.hamcrest.MatcherAssert.assertThat;
import org.hamcrest.Matchers;

public class FactorizerTests {

    private final Factorizer factorizer = Factorizer.getInstance();

    private List<Integer> expected, actual;
    private long n;

    @Test
    @Order(100)
    void test100_factorize_case_n_is_0() {
        n = 0L;
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty());
    }

    @Test
    @Order(101)
    void test101_factorize_case_n_is_1() {
        n = 1L;
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty());
    }

    @Test
    @Order(102)
    void test102_factorize_case_n_is_2() {
        n = 2L;
        expected = List.of(2);
        actual = factorizer.factorize(n);
        assertIterableEquals(expected, actual);
    }

    @Test
    @Order(103)
    void test103_factorize_case_n_is_3() {
        n = 3L;
        expected = List.of(3);
        actual = factorizer.factorize(n);
        assertIterableEquals(expected, actual);
    }

    @Test
    @Order(112)
    void test112_factorize_case_n_is_12() {
        n = 12L;
        expected = List.of(2, 2, 3);
        actual = factorizer.factorize(n);

        assertThat(actual, Matchers.containsInAnyOrder(expected.toArray()));
    }

    @Test
    @Order(200)
    void test200_factorize_other_regular_cases() {
        Stream.of(1L, 2L, 3L, 4L, 27L, 65536L, 10952347L, 100000039L)
            .forEach(n -> {
                actual = factorizer.factorize(n);
                assertTrue(actual != null);
            });
    }

    @Test
    @Order(300)
    void test300_factorize_corner_cases() {
        Stream.of(0L, 2147483646L, 2147483647L)
            .forEach(n -> {
                actual = factorizer.factorize(n);
                assertTrue(actual != null);
            });
    }

    @Test
    @Order(400)
    void test400_factorize_exception_cases() {
        Stream.of(-1L, -10L, -2147483648L)
            .forEach(n -> {
                try {
                    factorizer.factorize(n);
                    throw new AssertionError("Expected exception for n=" + n);
                } catch (IllegalArgumentException e) {
                    assertTrue(e.getMessage().contains("negative"));
                }
            });
    }
}