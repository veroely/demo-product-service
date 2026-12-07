package com.example.products.application.service;

import com.example.products.application.port.in.CalculateDiscountUseCase;

public class CalculateDiscountService implements CalculateDiscountUseCase {
    private final DiscountPolicy policy;

    public CalculateDiscountService(DiscountPolicy policy) {
        this.policy = policy;
    }

    @Override
    public double execute(double amount) {
        return policy.calculate(amount);
    }

}
