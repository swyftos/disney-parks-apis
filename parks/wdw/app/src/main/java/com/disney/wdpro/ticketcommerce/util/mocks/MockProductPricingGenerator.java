package com.disney.wdpro.ticketcommerce.util.mocks;

import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes28.dex */
public final class MockProductPricingGenerator {
    private MockProductPricingGenerator() {
    }

    public static ProductPricing generate() {
        BigDecimal bigDecimal = new BigDecimal(100);
        BigDecimal bigDecimal2 = new BigDecimal(10);
        return new ProductPricing.Builder().setSubtotal(bigDecimal).setTax(bigDecimal2).setTotal(bigDecimal.add(bigDecimal2)).setCurrency("USD").build();
    }
}
