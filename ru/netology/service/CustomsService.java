package ru.netology.service;

public class CustomsService {
    static final int RUB_TAX_RATE_PER_KG = 100;
    static final int KOP_TAX_RATE_PER_PRICE_RUB = 1;

    public static int calculateCustoms(int priceRub, int weightKg) {
        int weightTax, priceTax;
        weightTax = weightKg * RUB_TAX_RATE_PER_KG;
        priceTax = (priceRub * KOP_TAX_RATE_PER_PRICE_RUB) / 100;
        int result = weightTax + priceTax;
        return result;
    }
}
